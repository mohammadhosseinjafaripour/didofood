package co.silverpath.didofood.utils;

import android.Manifest;
import android.app.Activity;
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
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;


import com.soundcloud.android.crop.Crop;
import com.theartofdev.edmodo.cropper.CropImage;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import co.silverpath.didofood.R;
import co.silverpath.didofood.api.models.request.InsertUserAvatarRequest;
import co.silverpath.didofood.api.models.result.FavoriteStoresResult;
import co.silverpath.didofood.api.services.IApiResult;
import co.silverpath.didofood.api.services.didofoodUsersService;
import retrofit2.Call;
import retrofit2.Response;

import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
import static android.app.Activity.RESULT_OK;

/**
 * Created by android_sp on 11/18/2018.
 */

public class SpImagePiker{

    public static int RESULT_CROP = 400;
    public static int SpImagePikerRequestCode=1;
    IOnImageSelected iOnImageSelected;
    //    SpCustomToast spCustomToast;
    Activity activity;
    Context context;

    Bitmap bitmap;
    Uri imageUri;


    public SpImagePiker(Context context , Activity activity, IOnImageSelected iOnImageSelected) {
        this.activity=activity;
        this.iOnImageSelected = iOnImageSelected;
        checkPermission();
        this.context = context;
    }



    //مجوز را چک میکند و در صورت نداشتن مجوز
    //به متد گرفتن مجوز میفرستد
    public void checkPermission() {
        if (ContextCompat.checkSelfPermission(activity, Manifest.permission.READ_EXTERNAL_STORAGE) + ContextCompat.checkSelfPermission(activity, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            runTimePerssion();
            return;
        }

        getImageFromGallery();
    }


    //متدی جهت گرفتن مجوز دسترسی به گالری
    private void runTimePerssion(){
        ActivityCompat.requestPermissions(activity, new String[]{READ_EXTERNAL_STORAGE, WRITE_EXTERNAL_STORAGE}, 99);
    }


    //وقتی که مجوز داده یا نداده شد
    public void setOnPermissionResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults){
        switch (requestCode) {
            case 99: {

                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                    getImageFromGallery();

                } else {
//                    spCustomToast.whiteToast("مجوز دسترسی به گالری تایید نشد");
                }
                return;
            }

        }
    }

    public void setOnActivityResult(int requestCode, int resultCode, Intent data){
        try {



            if (requestCode == CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE) {
                CropImage.ActivityResult result = CropImage.getActivityResult(data);
                if (resultCode == RESULT_OK) {
                    Uri resultUri = result.getUri();
                    String imagePath = FileUtils.getPath(context,resultUri);
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    bitmap = BitmapFactory.decodeFile(imagePath, options);


                    ////////////
                    final Dialog dialog = new Dialog(activity);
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
                    if (bitmap!=null ){
                        imageView.setImageBitmap(bitmap);
//                    imageView.setImageURI(Crop.getOutput(data));
                    }

                    //ارسال عکس به سرور توسط سرویس
                    btnAccept.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                            insert_user_avatar();
//                            delete_user_avatar();
                            //delete last image

                        }
                    });



                    //بستن دیالوگ و انصراف از ارسال عکس
                    btnReject.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            dialog.dismiss();
                        }
                    });
//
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
//


////////////////////////


                } else if (resultCode == CropImage.CROP_IMAGE_ACTIVITY_RESULT_ERROR_CODE) {
                    Exception error = result.getError();
                }
            }


            if( data != null&&(requestCode == 1)&&resultCode==-1){


                Uri pickedImage = data.getData();
                CropImage.activity(pickedImage)
                        .start(activity);

            }

            if (requestCode == SpImagePikerRequestCode && null != data) {

                imageUri = data.getData();
                performCrop(imageUri);

            }
        } catch (Exception e) {
//            spCustomToast.redToast("خطا در عملیات");
        }
    }
    private void performCrop(Uri contentUri) {

        Uri destination = Uri.fromFile(new File(context.getCacheDir(), "cropped"));
        Crop.of(contentUri, destination).asSquare().start(activity);

    }



    //کاربر را به گالری میبرد برای انتخاب عکس
    private void getImageFromGallery(){
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        activity.startActivityForResult(intent, 1);
    }

    //برای برگرداندن اطلاعات مورد نظر
    public interface IOnImageSelected{
        void onLoadImage(@Nullable Uri imageUri, Bitmap imageBitmap, String imageString, String imageStringCompressed, String imageName, String imageExt);
    }

    //حذف عکس
    private void delete_user_avatar() {
//        spLoader();
        new didofoodUsersService(context).delete_user_avatar(new IApiResult<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();

//
//                    Log.i("getDocsCategoriesList", "yes");
//                    String getDocsCategoriesList = response.body();
                    insert_user_avatar();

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


    //اپدیت عکس
    private void insert_user_avatar() {
//        spLoader();

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream .toByteArray();
        String encoded = Base64.encodeToString(byteArray, Base64.DEFAULT);

        InsertUserAvatarRequest insertUserAvatarRequest = null;
        insertUserAvatarRequest.setFileData(encoded);
        insertUserAvatarRequest.setFileName(SpFileUtils.getFileName(SpFileUtils.getRealPathFromURI(context,imageUri)));
//
//
        new didofoodUsersService(context).insert_user_avatar( insertUserAvatarRequest, new IApiResult<Void>() {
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


}
