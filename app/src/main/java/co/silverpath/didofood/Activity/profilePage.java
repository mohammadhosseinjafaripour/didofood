package co.silverpath.didofood.Activity;

import android.Manifest;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import co.silverpath.didofood.R;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.SignInButton;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.theartofdev.edmodo.cropper.CropImage;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import co.silverpath.didofood.api.models.UpdateCustomerProfileRequest;
import co.silverpath.didofood.api.models.request.InsertUserAvatarRequest;
import co.silverpath.didofood.api.models.result.FavoriteStoresResult;
import co.silverpath.didofood.api.services.IApiResult;
import co.silverpath.didofood.api.services.didofoodCustomersService;
import co.silverpath.didofood.api.services.didofoodUsersService;
import co.silverpath.didofood.utils.FileUtils;
import co.silverpath.didofood.utils.SpFileUtils;
import co.silverpath.didofood.utils.SpImagePiker;
import retrofit2.Call;
import retrofit2.Response;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

public class profilePage extends AppCompatActivity implements View.OnClickListener {
    static final int REQUEST_TAKE_PHOTO = 5;
    SpImagePiker ImagePiker;
    Uri imageUri;
    String FileData;
    File mPhotoFile;
    Bitmap bitmap;


    ImageView male, female;
    TextView male_tv, female_tv;
    LinearLayout male_line, female_line;
    RelativeLayout male_click, female_click;
    String gender_status = "male";

    TextView name,lastName;
    RelativeLayout nextLevelContue;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        dispatchTakePictureIntent();
    }


    RelativeLayout selectPic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (true) {
            setContentView(R.layout.activity_profile_page);
        } else {

        }
        selectPic = findViewById(R.id.selectPic);
        selectPic.setOnClickListener(this);
        find();
        listener();

    }

    protected void showSelectKind() {

        Dialog dialog_CheckMedal = new Dialog(this, R.style.dialogFadeStyle);
        dialog_CheckMedal.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog_CheckMedal.setContentView(R.layout.dialog_select_picture);
        dialog_CheckMedal.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog_CheckMedal.setCanceledOnTouchOutside(false);
        dialog_CheckMedal.setCancelable(false);

        LinearLayout selectCamera = dialog_CheckMedal.findViewById(R.id.selectCamera);
        LinearLayout slectGallery = dialog_CheckMedal.findViewById(R.id.slectGallery);
        LinearLayout selectFile = dialog_CheckMedal.findViewById(R.id.slectGallery);


        selectCamera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog_CheckMedal.dismiss();
                checkPermissionCamera();
            }
        });

        slectGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                ImagePiker = new SpImagePiker(getApplication(), profilePage.this, new SpImagePiker.IOnImageSelected() {
                    @Override
                    public void onLoadImage(Uri imageUri, Bitmap imageBitmap, String imageString, String imageStringCompressed, String imageName, String imageExt) {


                        //کاربر تصویری انتخاب کرده یا خیر
                        if (imageExt != null && !imageExt.isEmpty()) {
                            Log.i("yyyy", "sssss");

                        }


                    }
                });

                dialog_CheckMedal.dismiss();
            }
        });

        dialog_CheckMedal.show();

        dialog_CheckMedal.setOnKeyListener(new Dialog.OnKeyListener() {

            @Override
            public boolean onKey(DialogInterface arg0, int keyCode,
                                 KeyEvent event) {
                if (keyCode == KeyEvent.KEYCODE_BACK) {
                    dialog_CheckMedal.dismiss();
                }
                return true;
            }
        });
    }


    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.selectPic:

                showSelectKind();

                break;
            case R.id.nextLevelContue:

                update_customer_profile();

                break;

        }


    }


    public void checkPermissionCamera() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            runTimePerssionCamera();
            return;
        }

        //getImageFromTakepic();
        dispatchTakePictureIntent();
    }

    //متدی جهت گرفتن مجوز دسترسی به گالری
    private void runTimePerssionCamera() {
        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, 100);
    }


    //این متد از fragment ارسال سند صدا زده میشود و برای این است
    //که فایل را به صورت استاندارد ساخته و نام گذاری کند
    //متدgetExternalFilesDir در fragmnet صدا زده نمیشد بنابراین با این روش
    //از اینجا صدا زدیم
    public File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );


        return image;
    }

    //برای /رفتن عکس
    private void dispatchTakePictureIntent() {

        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            // Create the File where the photo should go
            File photoFile = null;
            try {
                photoFile = createImageFile();
            } catch (IOException ex) {
                ex.printStackTrace();
                // Error occurred while creating the File
            }
            if (photoFile != null) {
                Uri photoURI = FileProvider.getUriForFile(this,
                        "co.silverpath.didofood" + ".provider",
                        photoFile);
                imageUri = photoURI;
                mPhotoFile = photoFile;
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, REQUEST_TAKE_PHOTO);

            }
        }
    }


    //نتیجه گرفتن عکس را برمی گرداند
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);




        //google sign in return :D
        if (requestCode == 50) {
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
            //data will be in this method
            handleSignInResult(task);
        }



        //vaghty az doorbin bar migade
        if ((requestCode == 5) && resultCode == -1) {

            Uri selectedImage = imageUri;

            CropImage.activity(selectedImage)
                    .start(this);

            ///vaghty az crop barmigarde
        } else if ((requestCode == 203) && resultCode == -1) {


            CropImage.ActivityResult result = CropImage.getActivityResult(data);

            Uri resultUri = result.getUri();
            String imagePath = FileUtils.getPath(this, resultUri);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            bitmap = BitmapFactory.decodeFile(imagePath, options);


            ////////////
            final Dialog dialog = new Dialog(this);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setContentView(R.layout.dialog_confirm_image_selected);
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().getDecorView().setBackgroundResource(android.R.color.transparent);
            dialog.setCanceledOnTouchOutside(true);

            //ست کردن ویوهای مورد نظر در دیالوگ
            RelativeLayout btnAccept, btnReject;
            ImageView imageView;
            imageView = dialog.findViewById(R.id.imageView);
            btnAccept = dialog.findViewById(R.id.btnAccept);
            btnReject = dialog.findViewById(R.id.btnReject);


            //ست کردن عکس انتخابی از گالری
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
//                    imageView.setImageURI(Crop.getOutput(data));
            }

//
            //ارسال عکس به سرور توسط سرویس
            btnAccept.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog.dismiss();

                    delete_user_avatar();
                    //delete last image

                }
            });
//
//
            //بستن دیالوگ و انصراف از ارسال عکس
            btnReject.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog.dismiss();
                }
            });

//
            dialog.show();
            dialog.setOnKeyListener(new Dialog.OnKeyListener() {
                @Override
                public boolean onKey(DialogInterface arg0, int keyCode,
                                     KeyEvent event) {
                    if (keyCode == KeyEvent.KEYCODE_BACK) {

                        dialog.dismiss();
                    }
                    return true;
                }
            });

            //vaghty mikhad vared result galery beshe
        } else if ((requestCode == 1) && resultCode == -1) {
            ImagePiker.setOnActivityResult(requestCode, resultCode, data);

        }


    }


    //حذف عکس
    private void delete_user_avatar() {
//        spLoader();
        new didofoodUsersService(this).delete_user_avatar(new IApiResult<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();

//
//                    Log.i("getDocsCategoriesList", "yes");
//                    String getDocsCategoriesList = response.body();
                    insert_user_avatar();

                } else {
                    Log.i("delete_user_avatar", "no1");
//                    spLoader.dismiss();
                }

            }

            @Override
            public void onFailure() {
//                spLoader.dismiss();
                insert_user_avatar();
                Log.i("delete_user_avatar", "no2");
            }

            @Override
            public void unableToConnection() {
//                spLoader.dismiss();
                insert_user_avatar();
                Log.i("delete_user_avatar", "no3");
            }
        });
    }


    //اپدیت عکس
    private void insert_user_avatar() {
//        spLoader();
        InsertUserAvatarRequest insertUserAvatarRequest = new InsertUserAvatarRequest();
        insertUserAvatarRequest.setFileData(SpFileUtils.imageToStringWithCompressed(this, null, bitmap));
        insertUserAvatarRequest.setFileName(getFileName(imageUri));
//        insertUserAvatarRequest.setFileData(getFileName(imageUri));
//
//
        new didofoodUsersService(this).insert_user_avatar(insertUserAvatarRequest, new IApiResult<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
//                    String getDocsCategoriesList = response.body();


                } else {
                    Log.i("getDocsCategoriesList", "no1");
//                    spLoader.dismiss();
                }
            }

            @Override
            public void onFailure() {
//                spLoader.dismiss();
                Log.i("getDocsCategoriesList", "no2");
            }

            @Override
            public void unableToConnection() {
//                spLoader.dismiss();
                Log.i("getDocsCategoriesList", "no3");
            }
        });
    }

    public void find() {


        male = findViewById(R.id.male);
        female = findViewById(R.id.female);
        male_tv = findViewById(R.id.male_tv);
        female_tv = findViewById(R.id.female_tv);
        male_line = findViewById(R.id.male_line);
        female_line = findViewById(R.id.female_line);
        female_click = findViewById(R.id.female_click);
        male_click = findViewById(R.id.male_click);

        name = findViewById(R.id.name);
        lastName = findViewById(R.id.lastName);
        nextLevelContue = findViewById(R.id.nextLevelContue);
        iniGoogleSignIn();
    }

    public void initGender() {
        if (gender_status.equals("male")) {
            male_tv.setTextColor(Color.parseColor("#ffab41"));
            female_tv.setTextColor(getResources().getColor(R.color.gray_dark));
            male_line.setVisibility(View.VISIBLE);
            female_line.setVisibility(View.INVISIBLE);
            male.setColorFilter(ContextCompat.getColor(profilePage.this, R.color.yellow), android.graphics.PorterDuff.Mode.SRC_IN);
            female.setColorFilter(ContextCompat.getColor(profilePage.this, R.color.gray_dark), android.graphics.PorterDuff.Mode.SRC_IN);
        } else {
            male_tv.setTextColor(getResources().getColor(R.color.gray_dark));
            female_tv.setTextColor(Color.parseColor("#ffab41"));
            male_line.setVisibility(View.INVISIBLE);
            female_line.setVisibility(View.VISIBLE);
            male.setColorFilter(ContextCompat.getColor(profilePage.this, R.color.gray_dark), android.graphics.PorterDuff.Mode.SRC_IN);
            female.setColorFilter(ContextCompat.getColor(profilePage.this, R.color.yellow), android.graphics.PorterDuff.Mode.SRC_IN);
        }
    }

    public void listener() {
        female_click.setOnClickListener(v -> {
            gender_status = "female";
            initGender();
        });
        male_click.setOnClickListener(v -> {
            gender_status = "male";
            initGender();
        });
    }

    public void iniGoogleSignIn()
    {
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken("809325864574-narhc54e0juh20bt9avb1fbmiefb280m.apps.googleusercontent.com")
                .requestEmail()
                .build();

        GoogleSignInClient mGoogleSignInClient = GoogleSignIn.getClient(this, gso);

        SignInButton signInButton = findViewById(R.id.sign_in_button);


        signInButton.setOnClickListener(v -> {

            Intent signInIntent = mGoogleSignInClient.getSignInIntent();
            startActivityForResult(signInIntent, 50);
        });
    }

    private void handleSignInResult(Task<GoogleSignInAccount> completedTask) {
        try {
            GoogleSignInAccount account = completedTask.getResult(ApiException.class);
            account.getFamilyName();
            account.getEmail();
            account.getIdToken();
            account.getPhotoUrl();
            Log.w("tags", "sucesss");

            Intent intentCustomerProfile = new Intent(profilePage.this, MainActivity.class);
            startActivity(intentCustomerProfile);


            //updateUI(account);
        } catch (ApiException e) {
            Log.w("tags", "signInResult:failed code=" + e.getStatusCode());
        }
    }




    public static String getFileName(Uri uri) {
        if (uri == null) return null;
        String fileName = null;
        String path = uri.getPath();
        int cut = path.lastIndexOf('/');
        if (cut != -1) {
            fileName = path.substring(cut + 1);
        }
        return fileName;
    }



    //    متدی آپدیت پروفایل
    private void update_customer_profile() {
//        spLoader();
        UpdateCustomerProfileRequest updateCustomerProfileRequest = new UpdateCustomerProfileRequest();
        updateCustomerProfileRequest.setFirstName(name.getText().toString());
        updateCustomerProfileRequest.setLastName(lastName.getText().toString());
        updateCustomerProfileRequest.setGender(1);
        new didofoodCustomersService(this).update_customer_profile(updateCustomerProfileRequest, new IApiResult<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    String getDocsCategoriesList = response.body();

                    Intent intentCustomerProfile = new Intent(profilePage.this, MainActivity.class);
                    startActivity(intentCustomerProfile);



                } else {
                    Log.i("getDocsCategoriesList", "no1");
//                    spLoader.dismiss();
                }
            }

            @Override
            public void onFailure() {
//                spLoader.dismiss();
                Log.i("getDocsCategoriesList", "no2");
            }

            @Override
            public void unableToConnection() {
//                spLoader.dismiss();
                Log.i("getDocsCategoriesList", "no3");
            }
        });
    }

}
