package com.example.a3d.Activity;

import android.content.Context;
import android.os.Bundle;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.example.a3d.R;

public class editProfile extends AppCompatActivity implements View.OnClickListener {


ImageView backButten;
RelativeLayout selectPic,acceptChange;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.content_edit_profile);
        init();

    }

    public void init(){
        backButten = findViewById(R.id.backButten);
        selectPic = findViewById(R.id.selectPic);
        acceptChange = findViewById(R.id.acceptChange);

        backButten.setOnClickListener(this);
        selectPic.setOnClickListener(this);
        acceptChange.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.backButten :
                finish();
                break;
            case R.id.selectPic :


                break;
            case R.id.acceptChange :


                break;

        }
    }
}
