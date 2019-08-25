package com.example.a3d.Activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;

import com.example.a3d.networks.api.models.request.IncreaseCustomerCreditRequest;
import com.example.a3d.networks.api.models.result.IncreaseCustomerCreditResult;
import com.example.a3d.networks.api.services.IApiResult;
import com.example.a3d.networks.api.services.didofoodCustomersService;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import retrofit2.Call;
import retrofit2.Response;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Toast;

import com.example.a3d.R;

public class additionCredit extends AppCompatActivity  implements View.OnClickListener{


    RelativeLayout addCredit,backButten;
    CardView addCredit1,addCredit2,addCredit3;
    EditText editTextCredit;
    String Amount;
    int stateButten=0;
    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addition_credit);

        init();

    }


    public void init(){
        addCredit = findViewById(R.id.addCredit);
        editTextCredit = findViewById(R.id.editTextCredit);
        addCredit1 = findViewById(R.id.addCredit1);
        addCredit2 = findViewById(R.id.addCredit2);
        addCredit3 = findViewById(R.id.addCredit3);
        backButten = findViewById(R.id.backButtenCredit);

        addCredit.setOnClickListener(this);
        addCredit1.setOnClickListener(this);
        addCredit2.setOnClickListener(this);
        addCredit3.setOnClickListener(this);
        backButten.setOnClickListener(this);
    }

    //متدی جهت گرفتن لینک افزایش اعتبار
    private void getCreaditData() {
//        spLoader();

        IncreaseCustomerCreditRequest increaseCustomerCreditRequest =  new IncreaseCustomerCreditRequest();
        if (Amount==null){
            Amount= editTextCredit.getText().toString();
        }

        if (Amount==null){
            Toast.makeText(this, "لطفا مبلغ را وارد کنید", Toast.LENGTH_LONG).show();
          return;
        }else {
            Log.i("logggg",Amount);
            increaseCustomerCreditRequest.setAddedAmount(Amount);
            new didofoodCustomersService(this).increase_customer_credit(increaseCustomerCreditRequest,new IApiResult<IncreaseCustomerCreditResult>() {
                @Override
                public void onResponse(Call<IncreaseCustomerCreditResult> call, Response<IncreaseCustomerCreditResult> response, boolean Successfull) {
                    if (Successfull) {
//                    spLoader.dismiss();

                        Log.i("getDocsCategoriesList", "yes");
                        IncreaseCustomerCreditResult increaseCustomerCreditResult = response.body();

                        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(increaseCustomerCreditResult.getPaymentUrl()));

                        startActivity(browserIntent);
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

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.addCredit:


                getCreaditData();

                break;
            case R.id.addCredit1:

                if(stateButten==1){
                    Amount=null;
                    stateButten=0;
                    addCredit1.setCardBackgroundColor((Color.parseColor("#ffffff")));
                }else {
                    Amount = "150000";
                    stateButten=1;
                    addCredit1.setCardBackgroundColor((Color.parseColor("#ffc75f")));
                    addCredit2.setCardBackgroundColor((Color.parseColor("#ffffff")));
                    addCredit3.setCardBackgroundColor((Color.parseColor("#ffffff")));
                }

                break;

            case R.id.addCredit2:


                if(stateButten==2){
                    Amount=null;
                    stateButten=0;
                    addCredit2.setCardBackgroundColor((Color.parseColor("#ffffff")));
                }else {
                    Amount = "100000";
                    stateButten=2;
                    addCredit1.setCardBackgroundColor((Color.parseColor("#ffffff")));
                    addCredit2.setCardBackgroundColor((Color.parseColor("#ffc75f")));
                    addCredit3.setCardBackgroundColor((Color.parseColor("#ffffff")));
                }



                break;

            case R.id.addCredit3:



                if(stateButten==3){
                    Amount=null;
                    stateButten=0;
                    addCredit3.setCardBackgroundColor((Color.parseColor("#ffffff")));
                }else {
                    Amount = "100000";
                    stateButten=3;

                    addCredit1.setCardBackgroundColor((Color.parseColor("#ffffff")));
                    addCredit2.setCardBackgroundColor((Color.parseColor("#ffffff")));
                    addCredit3.setCardBackgroundColor((Color.parseColor("#ffc75f")));             }


                break;

            case R.id.backButtenCredit:

                finish();
                break;
        }
    }
}
