package com.example.a3d.Activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

import com.example.a3d.utils.SpImagePiker;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;

import com.example.a3d.R;

public class profilePage extends AppCompatActivity implements View.OnClickListener {

    SpImagePiker ImagePiker;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        ImagePiker.setOnPermissionResult(requestCode, permissions, grantResults);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        ImagePiker.setOnActivityResult(requestCode, resultCode, data);
    }

    RelativeLayout selectPic;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_page);
        selectPic = findViewById(R.id.selectPic);

        selectPic.setOnClickListener(this);



    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.selectPic:

//
                //انتخاب عکس از گالری و ارسال به سرور
                 ImagePiker = new SpImagePiker(this, profilePage.this, new SpImagePiker.IOnImageSelected() {
                    @Override
                    public void onLoadImage(Uri imageUri, Bitmap imageBitmap, String imageString, String imageStringCompressed, String imageName, String imageExt) {


                        //کاربر تصویری انتخاب کرده یا خیر
                        if (imageExt != null && !imageExt.isEmpty()) {
                            Log.i("yyyy","sssss");

                        }


                    }
                });
//

                break;
        }
    }
}
