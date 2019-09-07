package co.silverpath.didofood.Activity;

import android.Manifest;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.pm.PackageManager;
import android.graphics.PixelFormat;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.ar.core.Anchor;
import com.google.ar.core.Frame;
import com.google.ar.core.HitResult;
import com.google.ar.core.Plane;
import com.google.ar.core.Trackable;
import com.google.ar.core.TrackingState;
import com.google.ar.sceneform.AnchorNode;
import com.google.ar.sceneform.Camera;
import com.google.ar.sceneform.Node;
import com.google.ar.sceneform.Sun;
import com.google.ar.sceneform.rendering.ModelRenderable;
import com.google.ar.sceneform.rendering.Renderable;
import com.google.ar.sceneform.ux.ArFragment;
import com.google.ar.sceneform.ux.TransformableNode;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import co.silverpath.didofood.Config;
import co.silverpath.didofood.Controller.ModelSurfaceView;
import co.silverpath.didofood.Controller.SceneLoader;
import co.silverpath.didofood.Database.DatabaseHelper;
import co.silverpath.didofood.Decompress;
import co.silverpath.didofood.DownloadFileAsync;
import co.silverpath.didofood.FileModel;
import co.silverpath.didofood.R;
import co.silverpath.didofood.preference.SharedPreference;
import co.silverpath.didofood.utils.Utils;


public class MainActivity extends AppCompatActivity {

    private ArFragment fragment;
    private boolean isTracking;
    private boolean isHitting;

    Boolean show_3d = false;
    Boolean find_once = false;
    LinearLayout gl_linearLayout = null;


    /*3D Model*/
    private int paramType;
    private Uri paramUri;
    private boolean immersiveMode = false;
    private float[] backgroundColor = new float[]{0.0f, 0.0f, 0.0f, 0.1f};
    private ModelSurfaceView gLView;
    private SceneLoader scene;
    private Handler handler;
    /*File name*/
    String file_path;
    Utils utils = new Utils();
    Boolean is_loaded = false;
    LinearLayout linearLayout = null;
    String store_id = "1";
    String url = "http://didofood.silverpathco.ir/SpFileHandler/90d15a0a-5334-405d-bc2c-280a9d212ab4.zip";
//    String url = "https://programchi.ir/example/dl.zip";


    /*cam*/

    android.hardware.Camera camera;
    SurfaceView surfaceView;
    SurfaceHolder surfaceHolder;
    android.hardware.Camera.PictureCallback rawCallback;
    android.hardware.Camera.ShutterCallback shutterCallback;
    android.hardware.Camera.PictureCallback jpegCallback;
    private final String tag = "VideoServer";

    LinearLayout view3d;


    private Handler handlers = new Handler();

    Boolean firstTimeRender = false;

    DatabaseHelper db;

    Boolean show = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        db = new DatabaseHelper(MainActivity.this);

        SharedPreference.getInstance().setAccessToken("CfDJ8NAy-byZrwtDq1PynHIUclx70kPkSKxLw3Cjp310pL3baHKeze2bxkvR_8IH3Nlwkw5fospqPgi8SZvpYHunzT7JDxJ5W-efy1yGPq5jqTKo8NpMSRVo8B4zGB8GziNC2_FvbS3Scjsn8DXpZg3bzf6-QbAefc3mTEGvwkQEWEmOcn_XNiVLnA4hAEYIGQtlI8keqgXGdOGDdJz1uIeTMg8uf3aLKtMTZRbHg4njrbuIdjGhvWJej-tA46v7gD7DodotyBjMIv9cO-kiYKpFTa8bBj4stCcqTyNGcUhPXw4C5_ZuPZ1mJ38o7YteLOnhdDEoEEiZcG7ygkWY6HF8YYaRFLvZ4HDnbhnlNe0vW25eRUnMYRQEPuwyrLrlyTCEQeQWNX8giso3Bqrlt5XRcpUzte-ekPS_rJZtdnRt6AQ0yxNU02D7EyBjbvRQ_NlutLt5AQqF0VS_raZobt2hb9AUqguSBbDDrpn85w8dlzkkPaP9WDBPSTj5siGQCHGM6cT1lfM8iYCDvajoGJVnptdDOm2_gS2dKd2DuBOWQ4Bp7STAiWE5eyBO6zEcwjSNOHLOvV00JKxqzmgeaYjd4ik_-KlII7TerUYzDR9GWP3JiY7fT2tR955ArJzSC6RbBRLmoYODafWAT2i23lEw-ZX0AuDKqcrs5HjUMvt2oCk5ryV0PYz8rfipI_zJTVLJuA");
        // TODO: 28/08/2019 get data from intent
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            setContentView(R.layout.activity_main);


            fragment = (ArFragment)
                    getSupportFragmentManager().findFragmentById(R.id.sceneform_fragment);
            fragment.getArSceneView().getScene().addOnUpdateListener(frameTime -> {
                fragment.onUpdate(frameTime);
                onUpdate();
            });

            if (fragment != null) {
                // hiding the plane discovery
                fragment.getPlaneDiscoveryController().hide();
                fragment.getPlaneDiscoveryController().setInstructionView(null);
                fragment.getArSceneView().getPlaneRenderer().setEnabled(false);
            }

            view3d = findViewById(R.id.view3d);
            if (utils.checkBuildVersionPermission()) {
                if (!utils.checkIfAlreadyhavePermission(MainActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE) || !utils.checkIfAlreadyhavePermission(MainActivity.this, Manifest.permission.CAMERA)) {
                    utils.requestForSpecificPermission(MainActivity.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.CAMERA});
                } else {
                    if (db.arExist(store_id).length() != 0) {
                        FileModel fileModel = ReadSDCard(store_id);
                        view3d.setVisibility(View.VISIBLE);
                        Load3DModel(view3d, fileModel.getPng(), fileModel.getObj());

                    } else {
                        downloadAndUnzipContent(url, store_id);
                    }
                }
            } else {
                if (db.arExist(store_id).length() != 0) {
                    Load3DModel(findViewById(R.id.view3d), ReadSDCard(store_id).getPng(), ReadSDCard(store_id).getObj());

                } else {
                    downloadAndUnzipContent(url, store_id);
                }
            }


        } else {
            setContentView(R.layout.activity_sinlgle_3dmodel);


            getWindow().setFormat(PixelFormat.UNKNOWN);
            surfaceView = findViewById(R.id.surfaceview);
            view3d = findViewById(R.id.view3d);
            surfaceHolder = surfaceView.getHolder();
            surfaceHolder.addCallback(new SurfaceHolder.Callback() {
                @Override
                public void surfaceCreated(SurfaceHolder surfaceHolder) {

                }

                @Override
                public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i1, int i2) {

                }

                @Override
                public void surfaceDestroyed(SurfaceHolder surfaceHolder) {

                }
            });
            surfaceHolder.setType(SurfaceHolder.SURFACE_TYPE_PUSH_BUFFERS);

            start_camera();


            if (utils.checkBuildVersionPermission()) {
                if (!utils.checkIfAlreadyhavePermission(MainActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE) || !utils.checkIfAlreadyhavePermission(MainActivity.this, Manifest.permission.CAMERA)) {
                    utils.requestForSpecificPermission(MainActivity.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.CAMERA});
                } else {
                    if (db.arExist(store_id).length() != 0) {
                        FileModel fileModel = ReadSDCard(store_id);
                        Load3DModel(view3d, fileModel.getPng(), fileModel.getObj());

                    } else {
                        downloadAndUnzipContent(url, store_id);
                    }
                }
            } else {
                if (db.arExist(store_id).length() != 0) {
                    Load3DModel(view3d, ReadSDCard(store_id).getPng(), ReadSDCard(store_id).getObj());

                } else {
                    downloadAndUnzipContent(url, store_id);
                }
            }


            Handler handler = new Handler();
            handler.postDelayed(() -> start_camera(), 8000);


        }


        handlers.post(runnable);


    }

    private Runnable runnable = new Runnable() {
        @Override
        public void run() {
            checkObj();
            handlers.postDelayed(runnable, 2000);
        }
    };


    private void onClear() {
        List<Node> children = new ArrayList<>(fragment.getArSceneView().getScene().getChildren());
        for (Node node : children) {
            if (node instanceof AnchorNode) {
                if (((AnchorNode) node).getAnchor() != null) {
                    ((AnchorNode) node).getAnchor().detach();
                }
            }
            if (!(node instanceof Camera) && !(node instanceof Sun)) {
                node.setParent(null);
            }
        }
    }

    public void checkObj() {
        List<Node> children = new ArrayList<>(fragment.getArSceneView().getScene().getChildren());
        if (children.size() == 2 && !show) {
            Toast.makeText(this, "no node" + children.size(), Toast.LENGTH_SHORT).show();
            if (linearLayout != null) {
                linearLayout.setVisibility(View.VISIBLE);
            }
            if (gl_linearLayout != null) {
                gl_linearLayout.setVisibility(View.VISIBLE);
                gLView.setVisibility(View.VISIBLE);
            }
        } else if (children.size() >= 2 && show) {
            Toast.makeText(this, "have nod" + children.size(), Toast.LENGTH_SHORT).show();
            if (linearLayout != null) {
                linearLayout.setVisibility(View.GONE);
            }
            linearLayout.setVisibility(View.GONE);
            if (gl_linearLayout != null) {
                gl_linearLayout.setVisibility(View.GONE);
                gLView.setVisibility(View.GONE);
            }
        }
    }

    //     Simple function to show/hide our FAB
    @SuppressLint("RestrictedApi")
    private void showFab(Boolean enabled) {
        if (enabled) {
            //floatingActionButton.setVisibility(View.VISIBLE);
            //floatingActionButton.setEnabled(true);
            show = true;
            linearLayout.setVisibility(View.GONE);
            if (gl_linearLayout != null) {
                gl_linearLayout.setVisibility(View.GONE);
            }
        } else {
            //floatingActionButton.setEnabled(false);
            //floatingActionButton.setVisibility(View.GONE);
            linearLayout.setVisibility(View.VISIBLE);
            show = false;
            if (gl_linearLayout != null) {
                gl_linearLayout.setVisibility(View.VISIBLE);
            }
        }
    }


    // Updates the tracking state
    @RequiresApi(api = Build.VERSION_CODES.N)
    private void onUpdate() {
        updateTracking();
        // Check if the devices gaze is hitting a plane detected by ARCore
        if (isTracking) {
            boolean hitTestChanged = updateHitTest();
            if (hitTestChanged) {

                if (!firstTimeRender) {
                    onClear();
                    addObject(Uri.parse("SpriteBottle.obj.sfb"));
                    firstTimeRender = true;
                }


                showFab(isHitting);
                if (gl_linearLayout != null) {
                    gl_linearLayout.setVisibility(View.GONE);
                    gLView.setVisibility(View.GONE);
                }
            } else {
                if (!show_3d) {

                    if (!find_once) {
                        linearLayout = findViewById(R.id.view3d);
                        find_once = true;
                    }
                    linearLayout.setVisibility(View.VISIBLE);
                    if (db.arExist(store_id).length() != 0) {
                        FileModel fileModel = ReadSDCard(store_id);
                        if (!is_loaded) {
                            Load3DModel(linearLayout, fileModel.getPng(), fileModel.getObj());
                            is_loaded = true;
                        } else {
                            gLView.setVisibility(View.VISIBLE);
                        }
                        gl_linearLayout = linearLayout;
                        show_3d = true;
                    }
                }
            }
        }

    }


    private boolean updateTracking() {
        Frame frame = fragment.getArSceneView().getArFrame();
        boolean wasTracking = isTracking;
        isTracking = frame.getCamera().getTrackingState() == TrackingState.TRACKING;
        return isTracking != wasTracking;
    }

    private boolean updateHitTest() {
        Frame frame = fragment.getArSceneView().getArFrame();
        Point pt = getScreenCenter();
        List<HitResult> hits;
        boolean wasHitting = isHitting;
        isHitting = false;
        if (frame != null) {
            hits = frame.hitTest(pt.x, pt.y);
            for (HitResult hit : hits) {
                Trackable trackable = hit.getTrackable();
                if ((trackable instanceof Plane &&
                        ((Plane) trackable).isPoseInPolygon(hit.getHitPose()))) {
                    isHitting = true;
                    break;
                }
            }
        }
        return wasHitting != isHitting;
    }

    private Point getScreenCenter() {
        View vw = findViewById(android.R.id.content);
        return new Point(vw.getWidth() / 2, vw.getHeight() / 2);
    }


    @RequiresApi(api = Build.VERSION_CODES.N)
    private void addObject(Uri model) {
        Frame frame = fragment.getArSceneView().getArFrame();
        Point pt = getScreenCenter();
        List<HitResult> hits;
        if (frame != null) {
            hits = frame.hitTest(pt.x, pt.y);
            for (HitResult hit : hits) {
                Trackable trackable = hit.getTrackable();
                if ((trackable instanceof Plane &&
                        ((Plane) trackable).isPoseInPolygon(hit.getHitPose()))) {
                    placeObject(fragment, hit.createAnchor(), model);
                    break;

                }
            }
        }
    }


    @RequiresApi(api = Build.VERSION_CODES.N)
    private void placeObject(ArFragment fragment, Anchor anchor, Uri model) {
        CompletableFuture<Void> renderableFuture =
                ModelRenderable.builder()
                        .setSource(fragment.getContext(), model)
                        .build()
                        .thenAccept(renderable -> addNodeToScene(fragment, anchor, renderable))
                        .exceptionally((throwable -> {
                            AlertDialog.Builder builder = new AlertDialog.Builder(this);
                            builder.setMessage(throwable.getMessage())
                                    .setTitle("Codelab error!");
                            AlertDialog dialog = builder.create();
                            dialog.show();
                            return null;
                        }));
    }

    private void addNodeToScene(ArFragment fragment, Anchor anchor, Renderable renderable) {
        AnchorNode anchorNode = new AnchorNode(anchor);
        TransformableNode node = new TransformableNode(fragment.getTransformationSystem());
        node.setRenderable(renderable);
        node.setParent(anchorNode);
        fragment.getArSceneView().getScene().addChild(anchorNode);
        node.select();
    }


    @Override
    protected void onResume() {
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
//                start_camera();
            }
        }, 2000);
        super.onResume();
    }

    private void captureImage() {
        // TODO Auto-generated method stub
        camera.takePicture(shutterCallback, rawCallback, jpegCallback);
    }

    private void start_camera() {
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.N) {
            try {
                camera = android.hardware.Camera.open();
            } catch (RuntimeException e) {
                Log.e(tag, "init_camera: " + e);
                return;
            }
            android.hardware.Camera.Parameters param;
            param = camera.getParameters();
            //modify parameter
            param.setPreviewFrameRate(60);
            camera.setParameters(param);
            camera.setDisplayOrientation(90);
            try {
                camera.setPreviewDisplay(surfaceHolder);
                camera.startPreview();
                //camera.takePicture(shutter, raw, jpeg)
            } catch (Exception e) {
                Log.e(tag, "init_camera: " + e);
                return;
            }
        }
    }

    private void stop_camera() {
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.N) {
            camera.stopPreview();
            camera.release();
        }
    }

    @Override
    protected void onStop() {
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.N) {
            stop_camera();

        }

        handlers.removeCallbacksAndMessages(null);
        super.onStop();
    }

    @TargetApi(Build.VERSION_CODES.JELLY_BEAN)
    private void setupOnSystemVisibilityChangeListener() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.JELLY_BEAN) {
            return;
        }
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(visibility -> {
            // Note that system bars will only be "visible" if none of the
            // LOW_PROFILE, HIDE_NAVIGATION, or FULLSCREEN flags are set.
            if ((visibility & View.SYSTEM_UI_FLAG_FULLSCREEN) == 0) {
                // The system bars are visible. Make any desired
                if (immersiveMode) hideSystemUIDelayed(5000);
            }
        });
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                if (immersiveMode) hideSystemUIDelayed(5000);
            }
        }
    }

    private void hideSystemUIDelayed(long millis) {
        handler.postDelayed(this::hideSystemUI, millis);
    }

    private void hideSystemUI() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            hideSystemUIKitKat();
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
            hideSystemUIJellyBean();
        }
    }

    @TargetApi(Build.VERSION_CODES.KITKAT)
    private void hideSystemUIKitKat() {
        final View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION // hide nav bar
                | View.SYSTEM_UI_FLAG_FULLSCREEN // hide status bar
                | View.SYSTEM_UI_FLAG_IMMERSIVE);
    }

    @TargetApi(Build.VERSION_CODES.JELLY_BEAN)
    private void hideSystemUIJellyBean() {
        final View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_LOW_PROFILE);
    }

    public void Load3DModel(LinearLayout view, String texture, String obj) {
        //Bundle bundle = getIntent().getExtras();
        //file_path = bundle.getString("file_name");
        String guid = db.getUuid(store_id).getAr_guid();

        Uri uri = Uri.fromFile(new File(Environment.getExternalStorageDirectory().getPath() + "/didofood/" + guid + "/" + obj));

        this.paramUri = uri;
        this.paramType = 0;
        this.immersiveMode = true;

        try {
            String[] backgroundColors = "(255 255 255 0.8".split(" ");
            backgroundColor[0] = Float.parseFloat(backgroundColors[0]);
            backgroundColor[1] = Float.parseFloat(backgroundColors[1]);
            backgroundColor[2] = Float.parseFloat(backgroundColors[2]);
            backgroundColor[3] = Float.parseFloat(backgroundColors[3]);
        } catch (Exception ex) {
            // Assuming default background color
        }

        handler = new Handler(getMainLooper());
        scene = new SceneLoader(this);
        scene.setTexture(texture);
        scene.setGuid(guid);
        scene.init();
        gLView = new ModelSurfaceView(this);
        view.addView(gLView);

        setupOnSystemVisibilityChangeListener();
    }


    public int getParamType() {
        return paramType;
    }

    public float[] getBackgroundColor() {
        return backgroundColor;
    }

    public SceneLoader getScene() {
        return scene;
    }

    public ModelSurfaceView getGLView() {
        return gLView;
    }

    public Uri getParamUri() {
        return paramUri;
    }

    public String getFile_path() {
        return file_path;
    }

    public void showPermissionError() {
        Toast.makeText(this, "permission error", Toast.LENGTH_SHORT).show();
        this.finish();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String permissions[],
                                           int[] grantResults) {
        switch (requestCode) {
            case 110: {
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED && grantResults[1] == PackageManager.PERMISSION_GRANTED) {
                    if (db.arExist(store_id).length() != 0) {
                        FileModel fileModel = ReadSDCard(store_id);
                        if (view3d != null)
                            Load3DModel(view3d, fileModel.getPng(), fileModel.getObj());
                        else
                            Load3DModel(linearLayout, fileModel.getPng(), fileModel.getObj());
                    } else {
                        downloadAndUnzipContent(url, store_id);
                    }
                } else {
                    showPermissionError();
                }
                return;
            }
        }
    }


    private void downloadAndUnzipContent(String file_url, String store_id) {
        String url = file_url;
        DownloadFileAsync download = new DownloadFileAsync(store_id, this, file -> {
            Log.i("dl", "file download completed");


            db.updateArValue(Config.KEY_AR_DOWNLOAD_STATUS, "true", store_id);
            db.updateArValue(Config.KEY_AR_EXIST, "true", store_id);
            Decompress unzip = new Decompress(MainActivity.this, file, store_id);
            unzip.unzip();


            Log.i("dl", "file unzip completed");
            //file.delete();
            Toast.makeText(MainActivity.this, "unzip", Toast.LENGTH_SHORT).show();

            FileModel fileModel = ReadSDCard(store_id);
            if (view3d != null) {
                Load3DModel(view3d, fileModel.getPng(), fileModel.getObj());
            } else {
                Load3DModel(linearLayout, fileModel.getPng(), fileModel.getObj());
            }


        });
        download.execute(url);
    }


    private FileModel ReadSDCard(String store_id) {
        File f = new File(Environment.getExternalStorageDirectory().toString() + "/didofood/" + db.getUuid(store_id).getAr_guid());

        FileModel fileModels = new FileModel();
        File[] files = f.listFiles();

        for (int i = 0; i < files.length; i++) {
            File file = files[i];
            String filePath = file.getPath();
            if (filePath.endsWith(".jpg") || filePath.endsWith(".png")) {
                fileModels.setPng(file.getName());
            } else if (filePath.endsWith(".obj")) {
                fileModels.setObj(file.getName());
            }
        }
        return fileModels;
    }

}

