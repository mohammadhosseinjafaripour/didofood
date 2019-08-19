package com.example.a3d.utils;
import android.Manifest;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;

import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;


import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.a3d.R;
import com.soundcloud.android.crop.Crop;

import java.io.File;


import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;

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
//        spCustomToast=new SpCustomToast(activity);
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




//    if (requestCode == 1 && resultCode == 1 && data != null) {
        // Let's read picked image data - its URI



//    }
            if( data != null){


                Uri pickedImage = data.getData();
                // Let's read picked image path using content resolver
                String[] filePath = {MediaStore.Images.Media.DATA};
                Cursor cursor = context.getContentResolver().query(pickedImage, filePath, null, null, null);
                cursor.moveToFirst();
                String imagePath = cursor.getString(cursor.getColumnIndex(filePath[0]));

                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                Bitmap bitmap = BitmapFactory.decodeFile(imagePath, options);
                cursor.close();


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
                        if (iOnImageSelected!=null){
                            try {
                                if(bitmap==null){
                                    return;
                                }
//                                if (imageUri==null){
//                                    return;
//                                }
                                iOnImageSelected.onLoadImage(null, bitmap
                                        ,SpFileUtils.imageToString(activity,null,bitmap)
                                        ,SpFileUtils.imageToStringWithCompressed(activity,null,bitmap)
                                        ,SpFileUtils.getFileName(SpFileUtils.getRealPathFromURI(activity,imageUri))
                                        ,SpFileUtils.getMimeType(activity,imageUri));

                            }catch (Exception e){}
                        }

                    }
                });


                //بستن دیالوگ و انصراف از ارسال عکس
                btnReject.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog.dismiss();
                    }
                });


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

//        try {
//            //Start Crop Activity
//            Intent cropIntent = new Intent("com.android.camera.action.CROP");
//
//           cropIntent.setDataAndType(SpFileUtils.bitmapToUri(context,SpFileUtils.imageUriToBitmap(context,contentUri)), "image/*");
//            // set crop properties
//            cropIntent.putExtra("crop", "true");
//            // indicate aspect of desired crop
//            cropIntent.putExtra("aspectX", 1);
//            cropIntent.putExtra("aspectY", 1);
//            // indicate output X and Y
//            cropIntent.putExtra("outputX", 400);
//            cropIntent.putExtra("outputY", 400);
//
//            // retrieve data on return
//            cropIntent.putExtra("return-data", true);
//            // start the activity - we handle returning in onActivityResult
//            activity.startActivityForResult(cropIntent, RESULT_CROP);
//        }
//        // respond to users whose devices do not support the crop action
//        catch (ActivityNotFoundException anfe) {
//            // display an error message
//            String errorMessage = "your device doesn't support the crop action!";
//            Toast toast = Toast.makeText(activity, errorMessage, Toast.LENGTH_SHORT);
//            toast.show();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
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

}
