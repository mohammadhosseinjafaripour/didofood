package com.example.a3d.Activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import com.example.a3d.amir.adapter.Best_pelatos_in_main_Adapter;
import com.example.a3d.amir.model_fake.Providers;
import com.example.a3d.networks.api.ApiService;
import com.example.a3d.networks.api.ServiceGenerator;
import com.example.a3d.networks.api.models.UpdateCustomerProfileRequest;
import com.example.a3d.networks.api.models.request.AddCustomerAddressRequest;
import com.example.a3d.networks.api.models.request.AddFavoriteStoreRequest;
import com.example.a3d.networks.api.models.request.IncreaseCustomerCreditRequest;
import com.example.a3d.networks.api.models.request.InsertUserAvatarRequest;
import com.example.a3d.networks.api.models.request.UpdateCustomerAddressRequest;
import com.example.a3d.networks.api.models.result.GetCustomerAddressesResult;
import com.example.a3d.networks.api.models.result.GetCustomerProfileInfoResult;
import com.example.a3d.networks.api.models.result.IncreaseCustomerCreditResult;
import com.example.a3d.networks.api.services.IApiResult;
import com.example.a3d.networks.api.services.didofoodCustomersService;
import com.example.a3d.networks.api.services.didofoodUsersService;
import com.example.a3d.utils.SpOnItemTouchListener;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import retrofit2.Call;
import retrofit2.Response;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

import android.util.Log;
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
        getProfileData();

        update_customer_profile();
    }


    //متدی جهت گرفتن اطلاعات پروفایل
    private void getProfileData() {
//        spLoader();
        Log.i("ZaryadDocsServicesss", "start");
        new didofoodCustomersService(this).get_customer_profile_info(new IApiResult<GetCustomerProfileInfoResult>() {
            @Override
            public void onResponse(Call<GetCustomerProfileInfoResult> call, Response<GetCustomerProfileInfoResult> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    GetCustomerProfileInfoResult getDocsCategoriesList = response.body();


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



    //    متدی آپدیت پروفایل
    private void update_customer_profile() {
//        spLoader();
        UpdateCustomerProfileRequest updateCustomerProfileRequest = null;
        new didofoodCustomersService(this).update_customer_profile(updateCustomerProfileRequest,new IApiResult<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    String getDocsCategoriesList = response.body();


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

    //    متدی اضافه کردن آدرس
    private void add_customer_address() {
//        spLoader();
        AddCustomerAddressRequest addCustomerAddressRequest = null;
        new didofoodCustomersService(this).add_customer_address(addCustomerAddressRequest,new IApiResult<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    String getDocsCategoriesList = response.body();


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

    //متد گرفتن آدرس ها
    private void get_customer_addresses() {
//        spLoader();
        new didofoodCustomersService(this).get_customer_addresses(  new IApiResult<GetCustomerAddressesResult>() {
            @Override
            public void onResponse(Call<GetCustomerAddressesResult> call, Response<GetCustomerAddressesResult> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    GetCustomerAddressesResult getDocsCategoriesList = response.body();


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

    //متدی گرفتن لیست علاقه مندی ها
    private void get_favorite_stores() {
//        spLoader();

        new didofoodCustomersService(this).get_favorite_stores(new IApiResult<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    String getDocsCategoriesList = response.body();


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

    //متدی اضافه گردن به لیست علاقه مندی ها
    private void add_favorite_store() {
//        spLoader();
        AddFavoriteStoreRequest addFavoriteStoreRequest = null;
        new didofoodCustomersService(this).add_favorite_store(addFavoriteStoreRequest ,  new IApiResult<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    String getDocsCategoriesList = response.body();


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



    //اپدیت آدرس ها
    private void update_customer_address() {
//        spLoader();
        UpdateCustomerAddressRequest updateCustomerAddressRequest=null;
        new didofoodCustomersService(this).update_customer_address( updateCustomerAddressRequest, new IApiResult<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    String getDocsCategoriesList = response.body();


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
