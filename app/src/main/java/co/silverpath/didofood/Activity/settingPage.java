package co.silverpath.didofood.Activity;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import co.silverpath.didofood.R;

import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

public class settingPage extends AppCompatActivity implements View.OnClickListener {


    CardView settingAcountUser;
    CardView language;
    CardView notification;
    CardView sendComents;
    CardView updateAplication;
    CardView rules;
    RelativeLayout exitRelativeLayout;


    LinearLayout settingLangurege;
    LinearLayout settingPart1;
    LinearLayout settingPart2;

    ImageView backButten;



    CardView putLanguegePersian;
    CardView putLanguegeEnglish;

    ImageView putLanguegePersianCheck;
    ImageView putLanguegeEnglishCheck;

    int StateLanguage = 0;


    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if(true){
            setContentView(R.layout.activity_setting_page);
        }else {
            setContentView(R.layout.en_activity_setting_page);
        }


        init();

    }

    public void init() {
        settingAcountUser = findViewById(R.id.settingAcountUser);
        language = findViewById(R.id.language);
        notification = findViewById(R.id.notification);
        sendComents = findViewById(R.id.sendComents);
        updateAplication = findViewById(R.id.updateAplication);
        rules = findViewById(R.id.rules);
        exitRelativeLayout = findViewById(R.id.exitRelativeLayout);

        settingLangurege = findViewById(R.id.settingLangurege);
        settingPart1 = findViewById(R.id.settingPart1);
        settingPart2 = findViewById(R.id.settingPart2);


        backButten = findViewById(R.id.backButten);


        putLanguegePersian = findViewById(R.id.putLanguegePersian);
        putLanguegeEnglish = findViewById(R.id.putLanguegeEnglish);


        putLanguegePersianCheck= findViewById(R.id.putLanguegePersianCheck);
        putLanguegeEnglishCheck= findViewById(R.id.putLanguegeEnglishCheck);

        settingAcountUser.setOnClickListener(this);
        language.setOnClickListener(this);
        notification.setOnClickListener(this);
        sendComents.setOnClickListener(this);
        updateAplication.setOnClickListener(this);
        rules.setOnClickListener(this);
        exitRelativeLayout.setOnClickListener(this);
        backButten.setOnClickListener(this);
        putLanguegePersian.setOnClickListener(this);
        putLanguegeEnglish.setOnClickListener(this);
    }



    protected void showDialogExit(){

        Dialog dialog_CheckMedal = new Dialog(this, R.style.dialogFadeStyle);
        dialog_CheckMedal.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog_CheckMedal.setContentView(R.layout.dialog_update_program);
        dialog_CheckMedal.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        dialog_CheckMedal.setCanceledOnTouchOutside(false);
        dialog_CheckMedal.setCancelable(false);

        TextView btn_cancel=dialog_CheckMedal.findViewById(R.id.exit);
        TextView btn_accept=dialog_CheckMedal.findViewById(R.id.cancle);


        btn_cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog_CheckMedal.dismiss();
            }
        });

        btn_accept.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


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

            case R.id.settingAcountUser:

                break;

            case R.id.language:
                Log.i("sssss","ssss");
                settingLangurege.setVisibility(View.VISIBLE);
                settingPart1.setVisibility(View.GONE);
                settingPart2.setVisibility(View.GONE);


                break;


            case R.id.notification:

                break;

            case R.id.sendComents:

                break;


            case R.id.updateAplication:

//                Intent intent = new Intent(Intent.ACTION_VIEW);
//                intent.setData(Uri.parse("bazaar://details?id=" + "PACKAGE_NAME"));
//                intent.setPackage("com.farsitel.bazaar");
//                startActivity(intent);




                final String appPackageName = getPackageName(); // getPackageName() from Context or Activity object
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + appPackageName)));
                } catch (android.content.ActivityNotFoundException anfe) {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + appPackageName)));
                }



                break;


            case R.id.rules:

                break;

            case R.id.exitRelativeLayout:



                showDialogExit();



                break;

            case R.id.backButten:

                if(settingLangurege.getVisibility()==View.VISIBLE){
                    settingPart1.setVisibility(View.VISIBLE);
                    settingPart2.setVisibility(View.VISIBLE);
                }else {
                    finish();
                }

                break;


            case R.id.putLanguegePersian:

                putLanguegePersianCheck.setVisibility(View.VISIBLE);
                putLanguegeEnglishCheck.setVisibility(View.GONE);
                StateLanguage=0;

                break;

            case R.id.putLanguegeEnglish:

                putLanguegePersianCheck.setVisibility(View.GONE);
                putLanguegeEnglishCheck.setVisibility(View.VISIBLE);
                StateLanguage=1;

                break;

            default:
                return;
        }
    }
}