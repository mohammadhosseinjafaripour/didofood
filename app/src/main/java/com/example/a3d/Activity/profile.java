package com.example.a3d.Activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import com.example.a3d.amir.adapter.Best_pelatos_in_main_Adapter;
import com.example.a3d.amir.model_fake.Providers;
import com.example.a3d.networks.api.ApiService;
import com.example.a3d.networks.api.ServiceGenerator;
import com.example.a3d.utils.SpOnItemTouchListener;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.example.a3d.R;

import java.util.ArrayList;
import java.util.List;

public class profile extends AppCompatActivity  implements View.OnClickListener{
    List<Providers> BestProviders = new ArrayList<>();
    RecyclerView best_resturan_recy;
    Best_pelatos_in_main_Adapter best_pelatos_in_main_adapter;
    RelativeLayout editUserAcount,idbuttenGetRezerve,reletiveTheAddress,bookmarkResturan,settingButten;
    ImageView creaditPage;
    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if(true){
            setContentView(R.layout.activity_profile);
        }else {
            setContentView(R.layout.en_activity_profile);
        }

        best_resturan_recy = findViewById(R.id.best_resturan_recy);
        best_resturan_recy.setLayoutManager(new LinearLayoutManager(profile.this, LinearLayoutManager.HORIZONTAL, false));
        best_resturan_recy.addOnItemTouchListener(new SpOnItemTouchListener());

        init();
        GetBestProviders();
    }

    public void init(){
        editUserAcount = findViewById(R.id.editUserAcount);
        idbuttenGetRezerve = findViewById(R.id.idbuttenGetRezerve);
        reletiveTheAddress = findViewById(R.id.reletiveTheAddress);
        bookmarkResturan = findViewById(R.id.bookmarkResturan);
        settingButten = findViewById(R.id.settingButten);
        creaditPage = findViewById(R.id.creaditPage);

        editUserAcount.setOnClickListener(this);
        idbuttenGetRezerve.setOnClickListener(this);
        reletiveTheAddress.setOnClickListener(this);
        bookmarkResturan.setOnClickListener(this);
        settingButten.setOnClickListener(this);
        creaditPage.setOnClickListener(this);
           }


    //متدی جهت گرفتن لیست تمامی پلاتو های منتخب
    void GetBestProviders() {

        ServiceGenerator serviceGenerator = new ServiceGenerator();
        ApiService apiService = serviceGenerator.createService(ApiService.class);

//            Request_Providers data = new Request_Providers();
//            data.setProviderGroup(1);
//
//            Call<Result_Providers> call = apiService.GetProviders(data);
//            call.enqueue(new Callback<Result_Providers>() {
//                @Override
//                public void onResponse(Call<Result_Providers> call, Response<Result_Providers> response) {
//
//                    if (!response.isSuccessful()) {
//                        myToast.show("خطا در ارتباط با سرور");
//                        layout_empty_best.setVisibility(View.VISIBLE);
//                        best_pelato_progress.setVisibility(View.GONE);
//                        return;
//                    }
//
//                    if (response.body().getResultCode() == 0) {
//
//                        BestProviders = response.body().getProviders();
        BestProviders.add(new Providers("ddd", "فست فود دلیشز", "ddd", "فست فود", "dss", "ddd", 44, true, true));
//                        best_pelato_progress.setVisibility(View.GONE);
//                        layout_empty_best.setVisibility(View.GONE);
        best_resturan_recy.setVisibility(View.VISIBLE);
        best_resturan_recy.setAdapter(best_pelatos_in_main_adapter = new Best_pelatos_in_main_Adapter(BestProviders, this));
        best_resturan_recy.scrollToPosition(BestProviders.size() - 1);
//
//
//                        if (BestProviders == null || BestProviders.size() == 0) {
//                            best_pelato_progress.setVisibility(View.GONE);
//                            layout_empty_best.setVisibility(View.VISIBLE);
//                        }
//
//                    } else {
//                        myToast.show(response.body().getMessage());
//                        best_pelato_progress.setVisibility(View.GONE);
//                        layout_empty_best.setVisibility(View.VISIBLE);
//                    }
//
//                }
//
//                @Override
//                public void onFailure(Call<Result_Providers> call, Throwable t) {
//                    best_pelato_progress.setVisibility(View.GONE);
//                    layout_empty_best.setVisibility(View.VISIBLE);
//                    myToast.show("خطا در اتصال به سرور");
//                }
//            });


    }


    @Override
    public void onClick(View view) {
        switch (view.getId()) {






            case R.id.creaditPage:

                Intent intentCreaditPage = new Intent(profile.this, additionCredit.class);
                startActivity(intentCreaditPage);
                break;

            case R.id.editUserAcount:

                Intent intent = new Intent(profile.this, editProfile.class);
                startActivity(intent);
                break;

            case R.id.idbuttenGetRezerve:

                Intent intentIdbuttenGetRezerve = new Intent(profile.this, RestaurantList.class);
                startActivity(intentIdbuttenGetRezerve);
                break;

            case R.id.reletiveTheAddress:

                break;

            case R.id.bookmarkResturan:

                Intent intenTbookmarkResturan = new Intent(profile.this, RestaurantListMontakhab.class);
                startActivity(intenTbookmarkResturan);
                break;

            case R.id.settingButten:

                Intent intentSettingButten = new Intent(profile.this, settingPage.class);
                startActivity(intentSettingButten);
                break;
        }
    }
}
