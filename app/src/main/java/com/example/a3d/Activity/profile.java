package com.example.a3d.Activity;

import android.content.Context;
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

import com.example.a3d.R;

import java.util.ArrayList;
import java.util.List;

public class profile extends AppCompatActivity {
    List<Providers> BestProviders = new ArrayList<>();
    RecyclerView best_resturan_recy;
    Best_pelatos_in_main_Adapter best_pelatos_in_main_adapter;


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

        GetBestProviders();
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

}
