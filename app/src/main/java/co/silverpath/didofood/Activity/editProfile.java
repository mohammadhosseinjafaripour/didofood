package co.silverpath.didofood.Activity;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import androidx.appcompat.app.AppCompatActivity;

import co.silverpath.didofood.R;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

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
