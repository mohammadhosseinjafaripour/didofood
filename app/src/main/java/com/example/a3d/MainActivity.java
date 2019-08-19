package com.example.a3d;

import android.content.res.Configuration;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.view.Surface;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.asha.vrlib.MDVRLibrary;
import com.example.a3d.utils.ShakeListener;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    LinearLayout shaking;
    private MDVRLibrary mVRLibrary;
    MediaPlayerWrapper mMediaPlayerWrapper = new MediaPlayerWrapper();
    LinearLayout gl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        find();
        viewPagerSetup();
        shakeEvent();
        hideView();


        //Uri uri = Uri.fromFile(new File(Environment.getExternalStorageDirectory().getPath() + "/test/" + /*getFile_path()*/"demo_video.mp4"));
        //initVRLibrary(uri);
        //mMediaPlayerWrapper.init();


    }

    public void viewPagerSetup() {
        ViewPager vpPager = findViewById(R.id.viewpager_main);
        List<PagerModel> pagerModels = new ArrayList<>();
        pagerModels.add(new PagerModel("https://i.ibb.co/TT8ThbJ/burger.png", "فست فود دلیشتز 1", "فست فود", "4.5", "4.5"));
        pagerModels.add(new PagerModel("https://i.ibb.co/TT8ThbJ/burger.png", "فست فود دلیشتز 1", "فست فود", "4.5", "4.5"));
        pagerModels.add(new PagerModel("https://i.ibb.co/TT8ThbJ/burger.png", "فست فود دلیشتز 1", "فست فود", "4.5", "4.5"));
        MyPagerAdapter adapterViewPager = new MyPagerAdapter(getSupportFragmentManager());

        List<Fragment> fragments = new ArrayList<>();
        for (int i = 0; i < pagerModels.size(); i++) {
            Bundle args = new Bundle();
            args.putString("img_url", pagerModels.get(i).img_url);
            args.putString("title", pagerModels.get(i).title);
            args.putString("sub_title", pagerModels.get(i).sub_title);
            args.putString("rate", pagerModels.get(i).rate);
            args.putString("star", pagerModels.get(i).star);
            fragments.add(0, FoodFragment.newInstance(pagerModels.get(i)));


            adapterViewPager.pushData(fragments);
            adapterViewPager.notifyDataSetChanged();
        }

        int pagerPadding = 80;
        vpPager.setClipToPadding(false);
        vpPager.setPadding(pagerPadding, 0, pagerPadding, 0);
        vpPager.setPageMargin(30);
        vpPager.setAdapter(adapterViewPager);
        vpPager.setCurrentItem(adapterViewPager.getCount());

        vpPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int i, float v, int i1) {
                GLSurfaceView glSurfaceView = new GLSurfaceView(MainActivity.this);
                glSurfaceView.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
                gl.removeAllViews();
                gl.addView(glSurfaceView);
                mMediaPlayerWrapper = null;
                mVRLibrary = null;
                mMediaPlayerWrapper = new MediaPlayerWrapper();
                Uri uri = Uri.fromFile(new File(Environment.getExternalStorageDirectory().getPath() + "/test/" + /*getFile_path()*/"demo_video" + i + ".mp4"));
                initVRLibrary(uri, glSurfaceView);
                mMediaPlayerWrapper.init();


            }

            @Override
            public void onPageSelected(int i) {

            }

            @Override
            public void onPageScrollStateChanged(int i) {

            }
        });
    }


    public void find() {
        shaking = findViewById(R.id.shaking);
        gl = findViewById(R.id.gl);
    }

    public void shakeEvent() {
        ShakeListener shakeListener = new ShakeListener(MainActivity.this);
        shakeListener.setOnShakeListener(new ShakeListener.OnShakeListener() {
            @Override
            public void onShake() {
                Toast.makeText(MainActivity.this, "wow your phone is shaking :D", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void hideView() {
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                shaking.animate().alpha(0.0f).setDuration(500);
            }
        }, 8000);


    }

    private void initVRLibrary(final Uri uri, GLSurfaceView glSurfaceView) {
        // new instance
        mVRLibrary = MDVRLibrary.with(MainActivity.this)
                .displayMode(MDVRLibrary.DISPLAY_MODE_NORMAL)
                .interactiveMode(MDVRLibrary.INTERACTIVE_MODE_MOTION_WITH_TOUCH)
                .asVideo(new MDVRLibrary.IOnSurfaceReadyCallback() {
                    @Override
                    public void onSurfaceReady(Surface surface) {
                        Uri path = uri;
                        mMediaPlayerWrapper.openRemoteFile(path.toString());
                        mMediaPlayerWrapper.prepare();
                        mMediaPlayerWrapper.setSurface(surface);
                    }
                })
                .build(glSurfaceView);
    }


    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        mVRLibrary.onOrientationChanged(MainActivity.this);
    }


}
