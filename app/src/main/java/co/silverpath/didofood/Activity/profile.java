package co.silverpath.didofood.Activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import co.silverpath.didofood.R;

import java.util.ArrayList;
import java.util.List;

import co.silverpath.didofood.amir.adapter.Best_pelatos_in_main_Adapter;
import co.silverpath.didofood.amir.model_fake.Providers;
import co.silverpath.didofood.api.ApiService;
import co.silverpath.didofood.api.ServiceGenerator;
import co.silverpath.didofood.api.models.UpdateCustomerProfileRequest;
import co.silverpath.didofood.api.models.request.AddCustomerAddressRequest;
import co.silverpath.didofood.api.models.request.UpdateCustomerAddressRequest;
import co.silverpath.didofood.api.models.result.FavoriteStoresResult;
import co.silverpath.didofood.api.models.result.GetCustomerAddressesResult;
import co.silverpath.didofood.api.models.result.GetCustomerProfileInfoResult;
import co.silverpath.didofood.api.services.IApiResult;
import co.silverpath.didofood.api.services.didofoodCustomersService;
import co.silverpath.didofood.utils.SpOnItemTouchListener;
import retrofit2.Call;
import retrofit2.Response;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

public class profile extends AppCompatActivity implements View.OnClickListener {
    List<Providers> BestProviders = new ArrayList<>();
    RecyclerView best_resturan_recy;
    Best_pelatos_in_main_Adapter best_pelatos_in_main_adapter;
    RelativeLayout editUserAcount, idbuttenGetRezerve, reletiveTheAddress, bookmarkResturan, settingButten;
    ImageView creaditPage, pictureOfProfile;

    TextView profileName, creaditNow;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (true) {
            setContentView(R.layout.activity_profile);
        } else {
            setContentView(R.layout.en_activity_profile);
        }

        best_resturan_recy = findViewById(R.id.best_resturan_recy);
        best_resturan_recy.setLayoutManager(new LinearLayoutManager(profile.this, LinearLayoutManager.HORIZONTAL, false));
        best_resturan_recy.addOnItemTouchListener(new SpOnItemTouchListener());

        init();
        GetBestProviders();
        getProfileData();

    }

    public static Bitmap getCircularBitmapFrom(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        float radius = bitmap.getWidth() > bitmap.getHeight() ? ((float) bitmap
                .getHeight()) / 2f : ((float) bitmap.getWidth()) / 2f;
        Bitmap canvasBitmap = Bitmap.createBitmap(bitmap.getWidth(),
                bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        BitmapShader shader = new BitmapShader(bitmap, Shader.TileMode.CLAMP,
                Shader.TileMode.CLAMP);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(shader);

        Canvas canvas = new Canvas(canvasBitmap);

        canvas.drawCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2,
                radius, paint);

        return canvasBitmap;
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

                    creaditNow.setText( getDocsCategoriesList.getCredit().toString()+" تومان" );
                    profileName.setText(getDocsCategoriesList.getFirstName().toString() + " " + getDocsCategoriesList.getLastName().toString());

                    Glide.with(profile.this)
                            .asBitmap()
                            .load(getDocsCategoriesList.getAvatarUrl())
                            .apply(new RequestOptions()
//                                .placeholder(R.drawable.pelato_dark)
//                                .error(R.drawable.pelato_dark)
                                    .diskCacheStrategy(DiskCacheStrategy.ALL))
                            .into(new SimpleTarget<Bitmap>() {
                                @Override
                                public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {


                                    Bitmap bitmapAsli = getCircularBitmapFrom(resource);

                                    pictureOfProfile.setImageBitmap(bitmapAsli);
                                }
                            });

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
        new didofoodCustomersService(this).add_customer_address(addCustomerAddressRequest, new IApiResult<String>() {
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
        new didofoodCustomersService(this).get_customer_addresses(new IApiResult<GetCustomerAddressesResult>() {
            @Override
            public void onResponse(Call<GetCustomerAddressesResult> call, Response<GetCustomerAddressesResult> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    GetCustomerAddressesResult body = response.body();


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
        UpdateCustomerAddressRequest updateCustomerAddressRequest = null;
        new didofoodCustomersService(this).update_customer_address(updateCustomerAddressRequest, new IApiResult<String>() {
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


    public void init() {
        editUserAcount = findViewById(R.id.editUserAcount);
        idbuttenGetRezerve = findViewById(R.id.idbuttenGetRezerve);
        reletiveTheAddress = findViewById(R.id.reletiveTheAddress);
        bookmarkResturan = findViewById(R.id.bookmarkResturan);
        settingButten = findViewById(R.id.settingButten);
        creaditPage = findViewById(R.id.creaditPage);
        pictureOfProfile = findViewById(R.id.pictureOfProfile);
        profileName = findViewById(R.id.profileName);
        creaditNow = findViewById(R.id.creaditNow);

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
