package co.silverpath.didofood.Activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.daimajia.slider.library.Animations.DescriptionAnimation;
import com.daimajia.slider.library.SliderLayout;
import com.daimajia.slider.library.SliderTypes.BaseSliderView;
import com.daimajia.slider.library.SliderTypes.DefaultSliderView;
import com.daimajia.slider.library.Tricks.ViewPagerEx;
import co.silverpath.didofood.BuildConfig;
import co.silverpath.didofood.R;
import com.nirhart.parallaxscroll.views.ParallaxScrollView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import co.silverpath.didofood.amir.adapter.Best_pelatos_in_main_Adapter;
import co.silverpath.didofood.amir.adapter.Kind_foot_Adapter;
import co.silverpath.didofood.amir.adapter.OfferPelatosInMain_Adapter;
import co.silverpath.didofood.amir.model_fake.Providers;
import co.silverpath.didofood.amir.model_fake.ProvidersKindOfFood;
import co.silverpath.didofood.amir.model_fake.Slider;
import co.silverpath.didofood.api.ApiService;
import co.silverpath.didofood.api.ServiceGenerator;
import co.silverpath.didofood.preference.SharedPreference;
import co.silverpath.didofood.utils.ConnectivityReceiver;
import co.silverpath.didofood.utils.SpOnItemTouchListener;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;


public class MainPage extends Activity implements View.OnClickListener, ConnectivityReceiver.ConnectivityReceiverListener,BaseSliderView.OnSliderClickListener, ViewPagerEx.OnPageChangeListener {


    RelativeLayout menuBtn, btn_search;
    Dialog dialog_internet_connection;
    ;
    private SliderLayout mDemoSlider;
    ImageView image_slider, logo;
    HashMap<Integer, String> url_images;
    List<Slider> SliderModel = new ArrayList<>();
    RecyclerView best_resturan_recy, offer_pelato_recy,new_resturan_recy,kind_food_resturan_recy;
    Best_pelatos_in_main_Adapter best_pelatos_in_main_adapter;
    ProgressBar best_pelato_progress, offer_pelato_progress;
    OfferPelatosInMain_Adapter offerPelatosInMain_adapter;
    Kind_foot_Adapter kind_foot_adapter;
    boolean exit = false;
    //        MyToast myToast;
    ParallaxScrollView paralax;
    Typeface typeface;
    List<Providers> BestProviders = new ArrayList<>();
    List<Providers> DiscountProviders = new ArrayList<>();
    List<ProvidersKindOfFood> KindOfFoodList = new ArrayList<>();
    LinearLayout layout_empty_best, layout_empty_discout;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.page_main);
        /*Fabric.with(this, new Crashlytics());*/
        SetUpView();
        Change_Status_Bar_Color();
        SetupMenu();


        if (isNetworkAvailable()) {

//                if (SharedPreference.getInstance().getIsLogin()) {
//                    getUserInfo();
//                }
            Check_Version_App();

//                if (!"".equals(SharedPreference.getInstance().getAccessToken()) && SharedPreference.getInstance().getIsLogin()) {
//                    getNewToken();
//                }

            GetImagesSlider();
            GetKindOfResturan();
            GetBestProviders();
            getDiscountProviders();
            newRestaurant();

        } else {
            CheckBroadcastConnection();
        }


//            //FCM
//            String token = FirebaseInstanceId.getInstance().getToken();
//            FirebaseMessaging.getInstance().subscribeToTopic("Pelart_Client");
//            if (SharedPreference.getInstance().getIsLogin() && token != null && !"".equals(token)) {
//                registerFCMId(token);
//            }


    }
    private void GetKindOfResturan(){

        ServiceGenerator serviceGenerator = new ServiceGenerator();
        ApiService apiService = serviceGenerator.createService(ApiService.class);


//            Request_Providers data = new Request_Providers();
//            data.setProviderGroup(2);
//
//            Call<Result_Providers> call = apiService.GetProviders(data);
//            call.enqueue(new Callback<Result_Providers>() {
//                @Override
//                public void onResponse(Call<Result_Providers> call, Response<Result_Providers> response) {
//
//                    if (!response.isSuccessful()) {
//                        offer_pelato_progress.setVisibility(View.GONE);
//                        layout_empty_discout.setVisibility(View.VISIBLE);
//                        myToast.show("خطا در ارتباط با سرور");
//                        return;
//                    }
//
//                    if (response.body().getResultCode() == 0) {
//
//                        DiscountProviders = response.body().getProviders();
        KindOfFoodList.add(new ProvidersKindOfFood("5","پیتزا"));
        KindOfFoodList.add(new ProvidersKindOfFood("5","سلامت"));
        KindOfFoodList.add(new ProvidersKindOfFood("5","رژیمی"));
        KindOfFoodList.add(new ProvidersKindOfFood("5","سلامت"));
//                        offer_pelato_progress.setVisibility(View.GONE);
//                        layout_empty_discout.setVisibility(View.GONE);
//                        offer_pelato_recy.setVisibility(View.VISIBLE);
        kind_food_resturan_recy.setAdapter(kind_foot_adapter = new Kind_foot_Adapter(KindOfFoodList, this));

        kind_food_resturan_recy.scrollToPosition(DiscountProviders.size() - 1);
//
//
//                        if (DiscountProviders == null || DiscountProviders.size() == 0) {
//                            offer_pelato_progress.setVisibility(View.GONE);
//                            layout_empty_discout.setVisibility(View.VISIBLE);
//                        }
//
//                    } else {
//                        myToast.show(response.body().getMessage());
//                        offer_pelato_progress.setVisibility(View.GONE);
//                        layout_empty_discout.setVisibility(View.VISIBLE);
//                    }
//
//                }
//
//                @Override
//                public void onFailure(Call<Result_Providers> call, Throwable t) {
//                    offer_pelato_progress.setVisibility(View.GONE);
//                    layout_empty_discout.setVisibility(View.VISIBLE);
//                    myToast.show("خطا در اتصال به سرور");
//
//                }
//            });


    }

    private void newRestaurant() {



        ServiceGenerator serviceGenerator = new ServiceGenerator();
        ApiService apiService = serviceGenerator.createService(ApiService.class);


//            Request_Providers data = new Request_Providers();
//            data.setProviderGroup(2);
//
//            Call<Result_Providers> call = apiService.GetProviders(data);
//            call.enqueue(new Callback<Result_Providers>() {
//                @Override
//                public void onResponse(Call<Result_Providers> call, Response<Result_Providers> response) {
//
//                    if (!response.isSuccessful()) {
//                        offer_pelato_progress.setVisibility(View.GONE);
//                        layout_empty_discout.setVisibility(View.VISIBLE);
//                        myToast.show("خطا در ارتباط با سرور");
//                        return;
//                    }
//
//                    if (response.body().getResultCode() == 0) {
//
//                        DiscountProviders = response.body().getProviders();
        DiscountProviders.add(new Providers("ddd", "فست فود دلیشز", "ddd", "فست فود", "dss", "ddd", 44, true, true));
//                        offer_pelato_progress.setVisibility(View.GONE);
//                        layout_empty_discout.setVisibility(View.GONE);
//                        offer_pelato_recy.setVisibility(View.VISIBLE);
        new_resturan_recy.setAdapter(offerPelatosInMain_adapter = new OfferPelatosInMain_Adapter(DiscountProviders, this));

        new_resturan_recy.scrollToPosition(DiscountProviders.size() - 1);
//
//
//                        if (DiscountProviders == null || DiscountProviders.size() == 0) {
//                            offer_pelato_progress.setVisibility(View.GONE);
//                            layout_empty_discout.setVisibility(View.VISIBLE);
//                        }
//
//                    } else {
//                        myToast.show(response.body().getMessage());
//                        offer_pelato_progress.setVisibility(View.GONE);
//                        layout_empty_discout.setVisibility(View.VISIBLE);
//                    }
//
//                }
//
//                @Override
//                public void onFailure(Call<Result_Providers> call, Throwable t) {
//                    offer_pelato_progress.setVisibility(View.GONE);
//                    layout_empty_discout.setVisibility(View.VISIBLE);
//                    myToast.show("خطا در اتصال به سرور");
//
//                }
//            });



    }


    //Cast All View
    void SetUpView() {
        mDemoSlider = findViewById(R.id.slider);
        best_resturan_recy = findViewById(R.id.best_pelato_recy);
        best_resturan_recy.setNestedScrollingEnabled(false);

        offer_pelato_recy = findViewById(R.id.offer_pelato_recy);
        new_resturan_recy = findViewById(R.id.new_resturan_recy);
        kind_food_resturan_recy = findViewById(R.id.kind_foot_recy);

        best_resturan_recy.setLayoutManager(new LinearLayoutManager(MainPage.this, LinearLayoutManager.HORIZONTAL, false));
        offer_pelato_recy.setLayoutManager(new LinearLayoutManager(MainPage.this, LinearLayoutManager.HORIZONTAL, false));
        new_resturan_recy.setLayoutManager(new LinearLayoutManager(MainPage.this, LinearLayoutManager.HORIZONTAL, false));
        kind_food_resturan_recy.setLayoutManager(new LinearLayoutManager(MainPage.this, LinearLayoutManager.HORIZONTAL, false));
        best_resturan_recy.addOnItemTouchListener(new SpOnItemTouchListener());
        offer_pelato_recy.addOnItemTouchListener(new SpOnItemTouchListener());
        new_resturan_recy.addOnItemTouchListener(new SpOnItemTouchListener());
        kind_food_resturan_recy.addOnItemTouchListener(new SpOnItemTouchListener());
//
//            myToast = new MyToast(MainActivity.this, 2600, Gravity.BOTTOM);
//            typeface = Typeface.createFromAsset(getAssets(), "yekanRegular.ttf");


        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

//                    spAnimationUtils.ScaleViewMediume(logo,400);
            }
        }, 1000);
    }


    private void registerFCMId(String token) {

//            silverpath.ir.pelart_client.networks.api.ServiceGenerator2 ServiceGenerator2 = new silverpath.ir.pelart_client.networks.api.ServiceGenerator2();
//            ApiService2 apiService2 = ServiceGenerator2.createService(ApiService2.class, "Bearer " + SharedPreference.getInstance().getAccessToken());
//
//            FCMRegisterID f = new FCMRegisterID();
//            f.setToken(token);
//            f.setTopic("Pelart_Client");
//            f.setDeviceType("android");
//            f.setDeviceCompany(getDeviceName());
//            f.setOsVersion(getAndroidVersion());
//
//            retrofit2.Call<Result> call = apiService2.fcmRegisterId(f);
//            call.enqueue(new Callback<Result>() {
//                @Override
//                public void onResponse(retrofit2.Call<Result> call, Response<Result> response) {
//
//                    if (!response.isSuccessful()) {
//                        return;
//                    }
//
//                    if (response.body().getResultCode() == 0) {
//                    }
//                }
//
//                @Override
//                public void onFailure(retrofit2.Call<Result> call, Throwable t) {
//                }
//            });
    }

    public String getDeviceName() {
        String manufacturer = Build.MANUFACTURER;
        String model = Build.MODEL;
        if (model.startsWith(manufacturer)) {
            return capitalize(model);
        } else {
            return capitalize(manufacturer) + " " + model;
        }
    }

    private String capitalize(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }
        char first = s.charAt(0);
        if (Character.isUpperCase(first)) {
            return s;
        } else {
            return Character.toUpperCase(first) + s.substring(1);
        }
    }

    public String getAndroidVersion() {
        String release = Build.VERSION.RELEASE;
        return release;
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


    void getDiscountProviders() {
        ServiceGenerator serviceGenerator = new ServiceGenerator();
        ApiService apiService = serviceGenerator.createService(ApiService.class);


//            Request_Providers data = new Request_Providers();
//            data.setProviderGroup(2);
//
//            Call<Result_Providers> call = apiService.GetProviders(data);
//            call.enqueue(new Callback<Result_Providers>() {
//                @Override
//                public void onResponse(Call<Result_Providers> call, Response<Result_Providers> response) {
//
//                    if (!response.isSuccessful()) {
//                        offer_pelato_progress.setVisibility(View.GONE);
//                        layout_empty_discout.setVisibility(View.VISIBLE);
//                        myToast.show("خطا در ارتباط با سرور");
//                        return;
//                    }
//
//                    if (response.body().getResultCode() == 0) {
//
//                        DiscountProviders = response.body().getProviders();
        DiscountProviders.add(new Providers("ddd", "فست فود دلیشز", "ddd", "فست فود", "dss", "ddd", 44, true, true));
//                        offer_pelato_progress.setVisibility(View.GONE);
//                        layout_empty_discout.setVisibility(View.GONE);
//                        offer_pelato_recy.setVisibility(View.VISIBLE);
        offer_pelato_recy.setAdapter(offerPelatosInMain_adapter = new OfferPelatosInMain_Adapter(DiscountProviders, this));

        offer_pelato_recy.scrollToPosition(DiscountProviders.size() - 1);
//
//
//                        if (DiscountProviders == null || DiscountProviders.size() == 0) {
//                            offer_pelato_progress.setVisibility(View.GONE);
//                            layout_empty_discout.setVisibility(View.VISIBLE);
//                        }
//
//                    } else {
//                        myToast.show(response.body().getMessage());
//                        offer_pelato_progress.setVisibility(View.GONE);
//                        layout_empty_discout.setVisibility(View.VISIBLE);
//                    }
//
//                }
//
//                @Override
//                public void onFailure(Call<Result_Providers> call, Throwable t) {
//                    offer_pelato_progress.setVisibility(View.GONE);
//                    layout_empty_discout.setVisibility(View.VISIBLE);
//                    myToast.show("خطا در اتصال به سرور");
//
//                }
//            });

    }


    private void setImageSlider() {

        HashMap<String,String> url_maps = new HashMap<String, String>();
        url_maps.put("Hannibal", "http://cdn3.nflximg.net/images/3093/2043093.jpg");
        url_maps.put("Big Bang Theory", "http://cdn3.nflximg.net/images/3093/2043093.jpg");
        url_maps.put("House of Cards", "http://cdn3.nflximg.net/images/3093/2043093.jpg");
        url_maps.put("Game of Thrones", "http://cdn3.nflximg.net/images/3093/2043093.jpg");

        for(String name : url_maps.keySet()){

            DefaultSliderView defaultSliderView = new DefaultSliderView(this);

            defaultSliderView
                    .image(url_maps.get(name))
                    .setScaleType(BaseSliderView.ScaleType.CenterInside)
                    .setOnSliderClickListener(this);

            mDemoSlider.addSlider(defaultSliderView);

//            //add your extra information
//            textSliderView.bundle(new Bundle());
//            textSliderView.getBundle()
//                        .putString("extra",name);
//
//           mDemoSlider.addSlider(textSliderView);
        }
        mDemoSlider.setPresetTransformer(SliderLayout.Transformer.Accordion);
        mDemoSlider.setPresetIndicator(SliderLayout.PresetIndicators.Center_Bottom);
        mDemoSlider.setCustomAnimation(new DescriptionAnimation());
        mDemoSlider.setDuration(4000);
        mDemoSlider.addOnPageChangeListener(this);
    }

//        @Override
//        public void onSliderClick(BaseSliderView slider) {

//            try {
//                if (isNetworkAvailable()) {
//
//                    String url = slider.getUrl();
//                    int p = 0;
//
//                    do {
//
//                        if (url.equals(url_images.get(p))) {
//
//                            if (SliderModel.get(p).getProviderId() != null && !SliderModel.get(p).getProviderId().equals("")) {
//                                Intent i = new Intent(MainActivity.this, Pelato_Page_Activity.class);
//                                i.putExtra("id", SliderModel.get(p).getProviderId());
//                                startActivity(i);
//                                overridePendingTransition(R.anim.slide_left_anim, R.anim.empty);
//                                return;
//                            } else {
//                                return;
//                            }
//
//                        /*Intent i = new Intent(MainActivity.this, ImageViewerActivity.class);
//                        i.putExtra("CURRENT_PAGE", p);
//                        i.putExtra("stat_page", "main_page");
//                        startActivity(i);
//                        return;*/
//
//                        } else {
//                            p++;
//                        }
//
//                    } while (p <= url_images.size());
//
//                } else {
//
//                    myToast.show("اتصال اینترنت خود را بررسی نمایید");
//                }
//            } catch (Exception e) {
//            }

//        }


    //Setup Menu
    private void SetupMenu() {

    }


    //Change status bar color
    void Change_Status_Bar_Color() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(Color.parseColor("#ed1b24"));
            window.setNavigationBarColor(Color.parseColor("#17181c"));
        }
    }


    //گرفتن اطلاعات کاربر
    public void getUserInfo() {

//            silverpath.ir.pelart_client.networks.api.ServiceGenerator2 ServiceGenerator2 = new silverpath.ir.pelart_client.networks.api.ServiceGenerator2();
//            ApiService2 apiService2 = ServiceGenerator2.createService(ApiService2.class, "Bearer " + SharedPreference.getInstance().getAccessToken());
//
//            Call<User_Info> call = apiService2.getUserInfo();
//            call.enqueue(new Callback<User_Info>() {
//                @Override
//                public void onResponse(Call<User_Info> call, Response<User_Info> response) {
//
//                    if (!response.isSuccessful()) {
//                        myToast.show("خطا در دریافت اطلاعات");
//                        return;
//                    }
//
//                    if (response.body().getResultCode() == 0) {
//
//                        SharedPreference.getInstance().setFullName(response.body().getUserInfo().getFullName());
//                        SharedPreference.getInstance().setMobile(response.body().getUserInfo().getMobile());
//                        SharedPreference.getInstance().setImageUrl(response.body().getUserInfo().getImageUrl());
//                        SharedPreference.getInstance().setUserCode(response.body().getUserInfo().getUserCode());
//                        SharedPreference.getInstance().setCredit(response.body().getUserInfo().getCredit().toString());
//                        SharedPreference.getInstance().setFirstName(response.body().getUserInfo().getFirstName());
//                        SharedPreference.getInstance().setLasttName(response.body().getUserInfo().getLastName());
//                        SharedPreference.getInstance().setEmail(response.body().getUserInfo().getEmail());
//
//
//                        try {
//                            MenuListFragment.SetUserInfo();
//                        } catch (Exception e) {
//                        }
//
//                    } else {
//                        myToast.show(response.body().getMessage());
//                    }
//                }
//
//                @Override
//                public void onFailure(Call<User_Info> call, Throwable t) {
//                    myToast.show("خطا در ارتباط با سرور");
//                    return;
//                }
//            });
    }


    //گرفتن عکس های اسلایدر بالای صفحه
    private void GetImagesSlider() {
        //test
        SliderModel.add(new Slider("1", "ssss", "https://ichef.bbci.co.uk/news/976/cpsprodpb/17E48/production/_108246879_phillotter.jpg"));
        setImageSlider();
        ServiceGenerator ServiceGenerator = new ServiceGenerator();
        ApiService apiService = ServiceGenerator.createService(ApiService.class);

//            Call<Slider_Model> call = apiService.GetSliders();
//            call.enqueue(new Callback<Slider_Model>() {
//                @Override
//                public void onResponse(Call<Slider_Model> call, Response<Slider_Model> response) {
//
//                    if (!response.isSuccessful()) {
//                        return;
//                    }
//
//                    if (response.body().getResultCode() == 0) {
//                        SliderModel = response.body().getSliders();
//                        if (SliderModel != null && SliderModel.size() != 0) {
//                            image_slider.setVisibility(View.GONE);
//                            setImageSlider();
//                        }
//
//                    }
//                }
//
//                @Override
//                public void onFailure(Call<Slider_Model> call, Throwable t) {
//
//                    return;
//                }
//            });

    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {

//                case R.id.drawer_icon:
//                    mDrawer.toggleMenu();
//                    break;
//
//
//                case R.id.btn_search:
//                    startActivity(new Intent(MainActivity.this, SearchActivity.class));
//                    overridePendingTransition(R.anim.slide_left_anim, R.anim.empty);
//                    break;

            default:
                return;

        }
    }


    @Override
    public void onBackPressed() {
//            if (!mDrawer.isMenuVisible()) {

//                if (exit) {
//                    finish();
//                    Intent intent = new Intent(Intent.ACTION_MAIN);
//                    intent.addCategory(Intent.CATEGORY_HOME);
//                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
//                    startActivity(intent);
//                    MainPage.this.overridePendingTransition(R.anim.empty, R.anim.slide_right_anim);
//                } else {
////                    myToast.show("برای خروج دوباره کلیک کنید");
//                    exit = true;
//                    new Handler().postDelayed(() -> exit = false, 3 * 1000);
//                }


//            } else {
////                mDrawer.closeMenu();
//                return;
//            }

    }


    //متدی جهت تمدید token
    private void getNewToken() {

        ServiceGenerator ServiceGenerator = new ServiceGenerator();
        ApiService apiService = ServiceGenerator.createServiceRawWithAuth(ApiService.class, "Bearer " + SharedPreference.getInstance().getAccessToken());

//            Call<LoginResults> call = apiService.refreshToken("refresh_token", SharedPreference.getInstance().getRefreshToken());
//            call.enqueue(new Callback<LoginResults>() {
//                @Override
//                public void onResponse(Call<LoginResults> call, Response<LoginResults> response) {
//
//                    try {
//
//                        if (response.body().getError() == null || response.body().getError().equals("")) {
//                            SharedPreference.getInstance().setAccessToken(response.body().getAccessToken());
//
//                        } else {
//                            Exit();
//                        }
//                    } catch (Exception e) {
//                        Exit();
//                    }
//                }
//
//                @Override
//                public void onFailure(Call<LoginResults> call, Throwable t) {
//                }
//            });
    }


    private void Exit() {
        SharedPreference.getInstance().setIsLogin(false);
        SharedPreference.getInstance().setAccessToken("");
        SharedPreference.getInstance().setRefreshToken("");
        SharedPreference.getInstance().setImageUrl("");
        SharedPreference.getInstance().setFullName("");
        SharedPreference.getInstance().setMobile("");
        SharedPreference.getInstance().setFirstName("");
        SharedPreference.getInstance().setLasttName("");
        SharedPreference.getInstance().setEmail("");
        SharedPreference.getInstance().setUserCode("");
        SharedPreference.getInstance().setCredit("");
//            Intent i = new Intent(MainActivity.this, LoginActivity.class);
//            startActivity(i);
//            overridePendingTransition(R.anim.empty, R.anim.slide_right_anim);
//            CustomToast.ShowToast("لطفا مجدد وارد حساب کاربری خود شوید شوید");
        finish();
    }


    void Check_Version_App() {
        String versionCode = BuildConfig.VERSION_NAME;

        ServiceGenerator serviceGenerator = new ServiceGenerator();
        ApiService apiService = serviceGenerator.createService(ApiService.class);

//            Check_version_request g = new Check_version_request();
//            g.setAppname("silverpath.ir.pelart_client");
//            g.setOname("android");
//            g.setVersion(versionCode);
//
//            Call<Check_version_result> call = apiService.CheckAppVersion(g);
//            call.enqueue(new Callback<Check_version_result>() {
//
//                @Override
//                public void onResponse(Call<Check_version_result> call, Response<Check_version_result> response) {
//
//
//                    try {
//
//                        if (!response.isSuccessful()) {
//                            return;
//                        }
//
//                        if (response.body().getResultCode()==0) {
//
//                            if (response.body().getMode() == 1) {
//                                return;
//                            } else if (response.body().getMode() == 2) {
//
//                                final Dialog dialog = new Dialog(MainActivity.this);
//
//                                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
//                                dialog.setContentView(R.layout.dialog_check_version);
//                                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
//                                dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
//                                dialog.setCancelable(true);
//
//                                RelativeLayout btn_update, btn_cancel;
//                                TextView message;
//
//                                btn_update = dialog.findViewById(R.id.btn_update);
//                                btn_cancel = dialog.findViewById(R.id.btn_cancel);
//                                message = dialog.findViewById(R.id.message);
//
//                                message.setText(response.body().getMessage());
//
//                                btn_update.setOnClickListener(new View.OnClickListener() {
//                                    @Override
//                                    public void onClick(View v) {
//                                        dialog.dismiss();
//                                        String url=response.body().getUrl();
//                                        if (url!=null && !url.isEmpty()){
//                                            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
//                                        }
//                                    }
//                                });
//
//                                btn_cancel.setOnClickListener(new View.OnClickListener() {
//                                    @Override
//                                    public void onClick(View v) {
//                                        dialog.dismiss();
//                                    }
//                                });
//
//
//                                dialog.show();
//
//                                dialog.setOnKeyListener(new Dialog.OnKeyListener() {
//
//                                    @Override
//                                    public boolean onKey(DialogInterface arg0, int keyCode,
//                                                         KeyEvent event) {
//                                        if (keyCode == KeyEvent.KEYCODE_BACK) {
//
//                                            dialog.dismiss();
//                                        }
//                                        return true;
//                                    }
//                                });
//
//                            } else {
//
//
//                                final Dialog dialog = new Dialog(MainActivity.this);
//
//                                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
//                                dialog.setContentView(R.layout.dialog_check_version);
//                                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
//                                dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
//
//                                dialog.setCancelable(false);
//
//                                RelativeLayout btn_update, btn_cancel;
//                                TextView message;
//
//                                btn_update = dialog.findViewById(R.id.btn_update);
//                                btn_cancel = dialog.findViewById(R.id.btn_cancel);
//                                btn_cancel.setVisibility(View.GONE);
//                                message = dialog.findViewById(R.id.message);
//
//                                message.setText(response.body().getMessage());
//
//                                btn_update.setOnClickListener(new View.OnClickListener() {
//                                    @Override
//                                    public void onClick(View v) {
//                                        dialog.dismiss();
//                                        String url=response.body().getUrl();
//                                        if (url!=null && !url.isEmpty()){
//                                            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
//                                        }
//                                    }
//                                });
//
//
//                                dialog.show();
//
//                                dialog.setOnKeyListener(new Dialog.OnKeyListener() {
//
//                                    @Override
//                                    public boolean onKey(DialogInterface arg0, int keyCode,
//                                                         KeyEvent event) {
//                                        if (keyCode == KeyEvent.KEYCODE_BACK) {
//                                            dialog.dismiss();
//                                            new Handler().postDelayed(new Runnable() {
//                                                @Override
//                                                public void run() {
//                                                    finish();
//                                                }
//                                            }, 500);
//                                        }
//                                        return true;
//                                    }
//                                });
//
//                            }
//
//
//                        }
//                    } catch (NullPointerException e) {
//                        e.printStackTrace();
//                    }
//                }
//
//                @Override
//                public void onFailure(Call<Check_version_result> call, Throwable t) {
//                    return;
//                }
//            });
    }


    //check internet
    private boolean isNetworkAvailable() {
        ConnectivityManager connectivityManager
                = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }


    private void CheckBroadcastConnection() {
//            boolean isConnected = ConnectivityReceiver.isConnected();
//            dialog_internet_connection(isConnected);
    }

//        private void dialog_internet_connection(boolean isConnected) {
//
//            if (isConnected) {
//                if (dialog_internet_connection!=null && dialog_internet_connection.isShowing()) {
//                    dialog_internet_connection.dismiss();
//
//
//                    if (BestProviders == null || BestProviders.size() == 0) {
//                        GetBestProviders();
//                    }
//
//                    if (DiscountProviders == null || DiscountProviders.size() == 0) {
//                        getDiscountProviders();
//                    }
//
//                    if (SliderModel == null || SliderModel.size() == 0) {
//                        GetImagesSlider();
//                    }
//                }
//
//            } else {
//                if (dialog_internet_connection!=null && dialog_internet_connection.isShowing()){
//                    return;
//                }
//                dialog_internet_connection = new Dialog(MainActivity.this, R.style.dialog_style);
//                dialog_internet_connection.requestWindowFeature(Window.FEATURE_NO_TITLE);
//                dialog_internet_connection.setContentView(R.layout.internet_dialog);
//
//                //REMOVE BACKGROUND
//                dialog_internet_connection.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
//                dialog_internet_connection.setCanceledOnTouchOutside(false);
//
////                MaterialRippleLayout again = dialog_internet_connection.findViewById(R.id.again_btn);
////                RelativeLayout cancel = dialog_internet_connection.findViewById(R.id.cancel);
////
////
////                cancel.setOnClickListener(new View.OnClickListener() {
////                    @Override
////                    public void onClick(View view) {
////                        dialog_internet_connection.dismiss();
////                        new Handler().postDelayed(new Runnable() {
////                            @Override
////                            public void run() {
////                                CheckBroadcastConnection();
////                            }
////                        }, 700);
////                    }
////                });
////
////                again.setOnClickListener(new View.OnClickListener() {
////                    @Override
////                    public void onClick(View v) {
////
////                        dialog_internet_connection.dismiss();
////
////                        new Handler().postDelayed(new Runnable() {
////                            @Override
////                            public void run() {
////                                CheckBroadcastConnection();
////                            }
////                        }, 700);
////                    }
////                });
//
//                dialog_internet_connection.show();
//
//                dialog_internet_connection.setOnKeyListener(new Dialog.OnKeyListener() {
//
//                    @Override
//                    public boolean onKey(DialogInterface arg0, int keyCode,
//                                         KeyEvent event) {
//                        if (keyCode == KeyEvent.KEYCODE_BACK) {
//
//                            dialog_internet_connection.dismiss();
//                            new Handler().postDelayed(new Runnable() {
//                                @Override
//                                public void run() {
//                                    CheckBroadcastConnection();
//                                }
//                            }, 700);
//                        }
//                        return true;
//                    }
//                });
//
//            }
//
//
//        }

    @Override
    public void onNetworkConnectionChanged(boolean isConnected) {
//            dialog_internet_connection(isConnected);
    }


    @Override
    protected void onResume() {
        super.onResume();
        final IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(ConnectivityManager.CONNECTIVITY_ACTION);
//            ConnectivityReceiver connectivityReceiver = new ConnectivityReceiver();
//            registerReceiver(connectivityReceiver, intentFilter);
        /*register connection status listener*/
//            App.getInstance().setConnectivityListener(this);

        SetupMenu();

//            if (PelatoPageTransfer.TimingIdsList != null && PelatoPageTransfer.TimingIdsList.size() != 0) {
//                PelatoPageTransfer.TimingIdsList.clear();
//            }
    }


    @Override
    public void onSliderClick(BaseSliderView slider) {

        try {
            if (isNetworkAvailable()) {

                String url = slider.getUrl();
                int p = 0;

                do {

                    if (url.equals(url_images.get(p))) {

                        if (SliderModel.get(p).getProviderId() != null && !SliderModel.get(p).getProviderId().equals("")) {
//                                Intent i = new Intent(MainActivity.this, Pelato_Page_Activity.class);
//                                i.putExtra("id", SliderModel.get(p).getProviderId());
//                                startActivity(i);
//                                overridePendingTransition(R.anim.slide_left_anim, R.anim.empty);
                            return;
                        } else {
                            return;
                        }

                        /*Intent i = new Intent(MainActivity.this, ImageViewerActivity.class);
                        i.putExtra("CURRENT_PAGE", p);
                        i.putExtra("stat_page", "main_page");
                        startActivity(i);
                        return;*/

                    } else {
                        p++;
                    }

                } while (p <= url_images.size());

            } else {

//                    myToast.show("اتصال اینترنت خود را بررسی نمایید");
            }
        } catch (Exception e) {
        }

    }

    @Override
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

    }

    @Override
    public void onPageSelected(int position) {

    }

    @Override
    public void onPageScrollStateChanged(int state) {

    }
}
