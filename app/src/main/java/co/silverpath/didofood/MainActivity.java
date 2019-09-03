package co.silverpath.didofood;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.RotateAnimation;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.asha.vrlib.MDVRLibrary;
import com.bumptech.glide.Glide;
import com.daimajia.slider.library.SliderLayout;
import com.daimajia.slider.library.SliderTypes.BaseSliderView;
import com.daimajia.slider.library.SliderTypes.DefaultSliderView;
import com.daimajia.slider.library.Tricks.ViewPagerEx;
import com.nirhart.parallaxscroll.views.ParallaxScrollView;
import com.psoffritti.slidingpanel.SlidingPanel;
import com.synnapps.carouselview.CarouselView;
import com.synnapps.carouselview.ImageListener;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import co.silverpath.didofood.Activity.NotificationListActivity;
import co.silverpath.didofood.amir.adapter.Best_pelatos_in_main_Adapter;
import co.silverpath.didofood.amir.adapter.Kind_foot_Adapter;
import co.silverpath.didofood.amir.adapter.Kind_foot_resturan_Adapter;
import co.silverpath.didofood.amir.adapter.Kind_resturan_Adapter;
import co.silverpath.didofood.amir.model_fake.Providers;
import co.silverpath.didofood.amir.model_fake.ProvidersKindOfFood;
import co.silverpath.didofood.amir.model_fake.ProvidersKindOfFoodMainPage;
import co.silverpath.didofood.amir.model_fake.Slider;
import co.silverpath.didofood.api.ApiService;
import co.silverpath.didofood.api.ServiceGenerator;
import co.silverpath.didofood.api.models.request.RequestGetStoreList;
import co.silverpath.didofood.api.models.request.RequestgetAdsBannersSlider;
import co.silverpath.didofood.api.models.result.GetAdsBannersSliderResult;
import co.silverpath.didofood.api.models.result.GetStoreListResult;
import co.silverpath.didofood.api.models.result.KindOfFood;
import co.silverpath.didofood.api.models.result.KindOfFoodResult;
import co.silverpath.didofood.api.models.result.Store;
import co.silverpath.didofood.api.services.IApiResult;
import co.silverpath.didofood.api.services.didfoodNotificationService;
import co.silverpath.didofood.api.services.didoAdsBanners;
import co.silverpath.didofood.api.services.didofoodCategoryService;
import co.silverpath.didofood.api.services.didofoodStore;
import co.silverpath.didofood.preference.SharedPreference;
import co.silverpath.didofood.utils.ConnectivityReceiver;
import co.silverpath.didofood.utils.OnSwipeTouchListener;
import co.silverpath.didofood.utils.ShakeListener;
import co.silverpath.didofood.utils.SpOnItemTouchListener;
import retrofit2.Call;
import retrofit2.Response;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

public class MainActivity extends AppCompatActivity implements View.OnClickListener, ConnectivityReceiver.ConnectivityReceiverListener, BaseSliderView.OnSliderClickListener, ViewPagerEx.OnPageChangeListener {


    LinearLayout shaking;
    private MDVRLibrary mVRLibrary;
    MediaPlayerWrapper mMediaPlayerWrapper = new MediaPlayerWrapper();
    LinearLayout gl;
    CurvedBottomNavigationView customView1;
    ImageView phone;

    CardView shop_cart;

    Boolean is_shaking_eanbled = false;

    LinearLayout row_1;

    TextView notification_count_tv;

    /*menu*/
    RelativeLayout menu;
    ImageView threedot, menu_icon;
    ViewGroup _root;
    SlidingPanel slidingPanel;
    View sliding_view;
    CardView menu_card;

    ViewPager vpPager;

    View secendLAyout;


    RelativeLayout notification_rv;
    /*end menu*/


    /*second menu in another layout*/

    private ExpandableListView expandableListView;

    private ExpandableListViewAdapter expandableListViewAdapter;

    private List<String> listDataGroup;

    private HashMap<String, List<ExpandableChildModel>> listDataChild;

    //should be more if you add more item to menu
    TextView[] tv = null;
    ImageView[] img = null;
    Integer[] foundView = null;

    /*end of second menu*/


    Boolean first = false;
    CardView close_btn;


    ////tarnsfer to mainPage

    RelativeLayout menuBtn, btn_search;
    Dialog dialog_internet_connection;
    ;
    private SliderLayout mDemoSlider;
    ImageView image_slider, logo;
    HashMap<Integer, String> url_images;
    List<Slider> SliderModel = new ArrayList<>();
    RecyclerView best_resturan_recy, Segustion_resturan_recy, new_resturan_recy, kind_food_resturan_recy, kind_resuran_resturan_recy;
    Best_pelatos_in_main_Adapter best_Providers_in_main_adapter;
    Best_pelatos_in_main_Adapter new_pelatos_in_main_adapter;
    Kind_foot_resturan_Adapter kind_foot_resturan_Adapter;
    ProgressBar best_pelato_progress, offer_pelato_progress;
    Best_pelatos_in_main_Adapter Segustion_adapter;
    Kind_foot_Adapter kind_foot_adapter;
    boolean exit = false;
    //        MyToast myToast;
    ParallaxScrollView paralax;
    Typeface typeface;
    List<Providers> BestProviders = new ArrayList<>();
    List<Providers> DiscountProviders = new ArrayList<>();
    List<ProvidersKindOfFoodMainPage> KindOfFoodList = new ArrayList<>();
    LinearLayout layout_empty_best, layout_empty_discout;

    ImageView ads1;
    ImageView ads2;
    ImageView ads3;

    List<ProvidersKindOfFood> kindOfFoodListResturans= new ArrayList<>();;
    ///
        String urlAds1="";
        String urlAds2="";
        String urlAds3="";

        List<String> urlAds = new ArrayList<>();
//    List<String> sampleImages = new ArrayList<>();
//    String[] sampleImages ;
    private Boolean run_once = false;


    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        //all method should be in this void
        first();
        GetVrProviders();


    }

    public void viewPagerSetup() {
        vpPager = findViewById(R.id.viewpager_main);

        int pagerPadding = 80;
        vpPager.setClipToPadding(false);
        vpPager.setPadding(pagerPadding, 0, pagerPadding, 0);
        vpPager.setPageMargin(30);


        vpPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int i, float v, int i1) {
                if (!run_once) {
                    GLSurfaceView glSurfaceView = new GLSurfaceView(MainActivity.this);
                    glSurfaceView.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

                    gl.removeAllViews();
                    gl.addView(glSurfaceView);
                    mMediaPlayerWrapper = null;
                    mVRLibrary = null;
                    mMediaPlayerWrapper = new MediaPlayerWrapper();
                    Uri uri = Uri.fromFile(new File(Environment.getExternalStorageDirectory().getPath() + "/test/" + /*getFile_path()*/"demo_video" + i + ".mp4"));
                    initVRLibrary(uri, glSurfaceView);
                    mMediaPlayerWrapper.init();
                    run_once = true;
                }

            }

            @Override
            public void onPageSelected(int i) {
                GLSurfaceView glSurfaceView = new GLSurfaceView(MainActivity.this);
                glSurfaceView.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

                gl.removeAllViews();
                gl.addView(glSurfaceView);
                mMediaPlayerWrapper = null;
                mVRLibrary = null;
                mMediaPlayerWrapper = new MediaPlayerWrapper();
                Uri uri = Uri.fromFile(new File(Environment.getExternalStorageDirectory().getPath() + "/test/" + /*getFile_path()*/"demo_video" + i + ".mp4"));
                initVRLibrary(uri, glSurfaceView);
                mMediaPlayerWrapper.init();
            }

            @Override
            public void onPageScrollStateChanged(int i) {
                //parnoram background in viewpager

            }
        });

    }


    public void find() {
        shaking = findViewById(R.id.shaking);
        gl = findViewById(R.id.gl);

        phone = findViewById(R.id.phone);



        /*menu*/

        menu = findViewById(R.id.menu);
        threedot = findViewById(R.id.threedot);
        _root = findViewById(R.id.linear);
        slidingPanel = findViewById(R.id.sliding_panel);
        sliding_view = findViewById(R.id.sliding_view);
        menu_card = findViewById(R.id.img);


        menu_icon = findViewById(R.id.menu_icon);
        notification_count_tv = findViewById(R.id.notification_count);

        shop_cart = findViewById(R.id.shop_cart);


        shop_cart.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ShopCartActivity.class);
            startActivity(intent);
        });

        close_btn = findViewById(R.id.close_btn);
        row_1 = findViewById(R.id.row_1);

        notification_rv = findViewById(R.id.notification_rv);


        close_btn.setOnClickListener(v -> {
            if (is_shaking_eanbled) {
                is_shaking_eanbled = false;
                threedot.setVisibility(View.VISIBLE);
                menu.setVisibility(View.VISIBLE);
                shop_cart.setVisibility(View.VISIBLE);
                vpPager.setVisibility(View.VISIBLE);
                customView1.setVisibility(View.VISIBLE);
                row_1.setVisibility(View.VISIBLE);
                close_btn.setVisibility(View.GONE);
            }
        });


        notification_rv.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NotificationListActivity.class);
            startActivity(intent);
        });


        /*end menu*/

    }

    public void shakeEvent() {
        ShakeListener shakeListener = new ShakeListener(MainActivity.this);
        shakeListener.setOnShakeListener(() -> {
            Toast.makeText(MainActivity.this, "wow your phone is shaking :D", Toast.LENGTH_SHORT).show();
            //gl.bringToFront();
            is_shaking_eanbled = true;
            close_btn.bringToFront();
            threedot.setVisibility(View.GONE);
            menu.setVisibility(View.GONE);
            shop_cart.setVisibility(View.GONE);
            vpPager.setVisibility(View.GONE);
            customView1.setVisibility(View.GONE);
            row_1.setVisibility(View.GONE);
            close_btn.setVisibility(View.VISIBLE);
        });
    }

    public static void sendViewToBack(final View child) {
        final ViewGroup parent = (ViewGroup) child.getParent();
        if (null != parent) {
            parent.removeView(child);
            parent.addView(child, 0);
        }
    }

    public void hideView() {
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                shaking.animate().alpha(0.0f).setDuration(500);
            }
        }, 8000);


    }

    private void initVRLibrary(final Uri uri, GLSurfaceView glSurfaceView) {
        // new instance
        mVRLibrary = null;
        mMediaPlayerWrapper = new MediaPlayerWrapper();
        mVRLibrary = MDVRLibrary.with(MainActivity.this)
                .displayMode(MDVRLibrary.DISPLAY_MODE_NORMAL)
                .interactiveMode(MDVRLibrary.INTERACTIVE_MODE_MOTION_WITH_TOUCH)
                .asVideo(surface -> {
                    Uri path = uri;
                    mMediaPlayerWrapper.openRemoteFile(path.toString());
                    mMediaPlayerWrapper.prepare();
                    mMediaPlayerWrapper.setSurface(surface);
                })
                .build(glSurfaceView);

        mVRLibrary.onResume(this);
    }



    /*menu*/

    public void bringTofront() {

        //bring menu icon to front in main page
        menu.bringToFront();
        threedot.bringToFront();
        menu_card.bringToFront();
    }


    public void loadMenu() {
        //make special sephere
        customView1 = findViewById(R.id.customBottomBar);

        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 150);
        params.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM);
        customView1.setLayoutParams(params);
        customView1.inflateMenu(R.menu.menu);

        //_root.addView(customView1);

        menu.setOnClickListener(v -> {
            startAnimation(menu);

            LayoutInflater inflator = getLayoutInflater();
            View view = inflator.inflate(R.layout.page_main, null, false);
            view.startAnimation(AnimationUtils.loadAnimation(this, R.anim.up));
            secendLAyout = view;
            view.findViewById(R.id.scrollable).setOnTouchListener(new OnSwipeTouchListener(MainActivity.this) {
                public void onSwipeBottom() {
                    // view.findViewById(R.id.scrollable).bringToFront();
                    //check the scrollview is at top or not
                    if (!view.findViewById(R.id.scrollable).canScrollVertically(-1)) {
                        // top of scroll view
                        LayoutInflater inflator = getLayoutInflater();
                        View view = inflator.inflate(R.layout.activity_main2, null, false);
                        view.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, R.anim.down));
                        setContentView(view);
                        secendLAyout = null;
                        first();
                        //for main page if you need
                    }
                }


            });

            setContentView(view);
            second();
            //overridePendingTransition(android.R.anim.fade_in,R.anim.up);
            //slidingPanel.toggle();

        });
        slidingPanel.setSlideDuration(500);
        slidingPanel.slideTo(slidingPanel.getState());

        bringTofront();

    }


    public void first() {
        //first activty code should be here
        find();
        viewPagerSetup();
        shakeEvent();
        hideView();
        loadMenu();


    }

    public void second() {

        /*second activty find and code should came here*/

        find2();
        TransparentCircle customView1 = new TransparentCircle(getApplicationContext());

        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 150);
        params.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM);

        customView1.setLayoutParams(params);

        _root.addView(customView1);

        menu.setOnClickListener(v -> {
            slidingPanel.setVisibility(View.VISIBLE);
            slidingPanel.toggle();
        });

        //don't add more event to slidingPanel got bug just use below addSlideListener
        slidingPanel.setSlideDuration(500);
        slidingPanel.slideTo(slidingPanel.getState());
        slidingPanel.addSlideListener((slidingPanel, panelState, aFloat) -> {
            switch (panelState) {
                case EXPANDED: {
                    slidingPanel.setVisibility(View.VISIBLE);
                    break;
                }
                case COLLAPSED: {
                    slidingPanel.setVisibility(View.GONE);
                    break;
                }
                case SLIDING: {
                    slidingPanel.setVisibility(View.VISIBLE);

                    break;
                }
            }
            return null;
        });
        bringTofront2();

        initViews();

        // initializing the listeners
        initListeners();

        // initializing the objects
        initObjects();

        // preparing list data
        initListData();


        expandableListView.setOnTouchListener((v, event) -> {
            int action = event.getAction();
            switch (action) {
                case MotionEvent.ACTION_DOWN:
                    // Disallow ScrollView to intercept touch events.
                    v.getParent().requestDisallowInterceptTouchEvent(true);
                    break;

                case MotionEvent.ACTION_UP:
                    // Allow ScrollView to intercept touch events.
                    v.getParent().requestDisallowInterceptTouchEvent(false);
                    break;
            }

            // Handle ListView touch events.
            v.onTouchEvent(event);
            return true;
        });


        shop_cart.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ShopCartActivity.class);
            startActivity(intent);
        });


        /////


        SetUpView();
        Change_Status_Bar_Color();
        SetupMenu();

///
        SharedPreference.getInstance().setIsLogin(true);
        SharedPreference.getInstance().setAccessToken("CfDJ8E5pEu-PXUJGvRbjX3r64wEEYupSR0sr4dM26ifTdi5o2slYpnpX3kd4r7A1TGAp-Flcq7tuCeuZzDvs6cLUmI8FFOBp0I1uW9SK9k8uHI7wrAN5QHWPk0WjX5tlzv-tGPy0IPY9UlI2SM-jxpE4VBZmR8clYZFtR10k-zpcIsN316jX6QxpEw8_cAU_TVgF75VclDwF-AYlZzrYcDCptO70sTQZ2mHH3Otyl2WYv2mD3La-ZeKDxqHjWi7Bg9i5fvvPrKZTY6tjJv-XB2pMsGYd5-77YJ_zNdhvmM5RymyjaQ_1eqOkse2tYtwX29uGYCccz2fxVEE06paiZo8b3e2diOS1XGEjGjbfMd1czssZnx0fCHTDO3k3ZD6XzoVlUkhDuPQT6-P_xZSFX-hXLzBnBK6RCgsGQmdEYSxf-KAauJfUkhd_Hg3gUX4zwoCWGpiVsAf354jsBdfEpBIIpvfEfp-EdF_tG1jcKZUZWIEmzS539mxbO0QR3-ReLcJMtBabg9_E17coDdG-AMRslbUlERDDga9vIR99qUgp3zv8ObE1v9Dz7xb3oa-dY0lemapHxzaDBic4Rov_3IH3UohNXUt_nKOALZxGjH3RyjQ9ZRYMOqC2qGSI9gxbZUYa44tSt9aY2f_P8L4WryVeAZ4CR_qbW2bur6ib-9vSPgcJSU8nzXlpuw2mSHCZ0a35Ew");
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
            GetKindOfStore();


            GetBestProviders();
            getSegustionProviders();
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

////
    }

    private void startAnimation(View view) {

        RotateAnimation rotate = new RotateAnimation(
                0, 360,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
        );
        rotate.setDuration(100);
        rotate.setRepeatCount(1);
        rotate.setRepeatCount(Animation.INFINITE);
        rotate.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {

            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });
        view.startAnimation(rotate);
    }


    /*end menu*/


    /*second menu in another layout*/

    public void find2() {
        menu = findViewById(R.id.menu);
        threedot = findViewById(R.id.threedot);
        _root = findViewById(R.id.linear);
        slidingPanel = findViewById(R.id.sliding_panel);
        sliding_view = findViewById(R.id.sliding_view);
        menu_card = findViewById(R.id.img);


        shop_cart = findViewById(R.id.shop_cart);


        LinearLayout profile = findViewById(R.id.profile);
        profile.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, co.silverpath.didofood.Activity.profile.class);
            startActivity(intent);
        });

      /*  title_category.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, List_kind_foot.class);
            startActivity(intent);
        });

        title_home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                Intent intent = new Intent(MainActivity.this, SingleResturanActivity.class);
                startActivity(intent);
            }
        });*/


    }

    public void bringTofront2() {
        menu.bringToFront();
        threedot.bringToFront();
        menu_card.bringToFront();
    }


    /**
     * method to initialize the views
     */
    private void initViews() {

        expandableListView = findViewById(R.id.expandableListView);
        expandableListView.setChildDivider(getResources().getDrawable(R.color.transparent));
        expandableListView.setDivider(getResources().getDrawable(R.color.transparent));
        expandableListView.setDividerHeight(2);


    }

    private void initListeners() {

        expandableListView.setOnChildClickListener((parent, v, groupPosition, childPosition, id) -> {
            Toast.makeText(
                    getApplicationContext(),
                    listDataGroup.get(groupPosition)
                            + " : "
                            + listDataChild.get(
                            listDataGroup.get(groupPosition)).get(
                            childPosition), Toast.LENGTH_SHORT)
                    .show();
            return false;
        });

        final int[] prevExpandPosition = {-1};
        expandableListView.setOnGroupExpandListener(groupPosition -> {
            if (prevExpandPosition[0] >= 0 && prevExpandPosition[0] != groupPosition) {
                expandableListView.collapseGroup(prevExpandPosition[0]);
            }
            prevExpandPosition[0] = groupPosition;
        });

        expandableListView.setOnGroupClickListener((parent, v, groupPosition, id) -> {
            setListViewHeight(parent, groupPosition);

            for (int i = 0; i < 5; i++) {
                if (foundView[groupPosition] == -15) {
                    tv[groupPosition] = v.findViewById(R.id.textViewGroup);
                    img[groupPosition] = v.findViewById(R.id.image);
                }
            }


            foundView[groupPosition] = groupPosition;


            for (int i = 0; i < 5; i++) {
                if (tv[i] != null) {
                    tv[i].setTextColor(getResources().getColor(R.color.gray));
                    img[i].setColorFilter(ContextCompat.getColor(MainActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
                }
            }

            tv[groupPosition].setTextColor(getResources().getColor(R.color.yellow));
            img[groupPosition].setColorFilter(ContextCompat.getColor(MainActivity.this, R.color.yellow), android.graphics.PorterDuff.Mode.SRC_IN);


            Toast.makeText(getApplicationContext(),
                    listDataGroup.get(groupPosition) + " " + getString(R.string.text_expanded),
                    Toast.LENGTH_SHORT).show();

            return false;
        });

        expandableListView.setOnGroupCollapseListener(new ExpandableListView.OnGroupCollapseListener() {

            @Override
            public void onGroupCollapse(int groupPosition) {
                Toast.makeText(getApplicationContext(),
                        listDataGroup.get(groupPosition) + " " + getString(R.string.text_collapsed),
                        Toast.LENGTH_SHORT).show();

            }
        });

    }

    /**
     * method to initialize the objects
     */
    private void initObjects() {

        // initializing the list of groups
        listDataGroup = new ArrayList<>();

        // initializing the list of child
        listDataChild = new HashMap<>();

        // initializing the adapter object
        List<Integer> integers = new ArrayList<>();

        integers.add(R.drawable.ic_home);
        integers.add(R.drawable.ic_360);
        integers.add(R.drawable.ic_table);
        integers.add(R.drawable.ic_bag);
        integers.add(R.drawable.ic_category);


        tv = new TextView[integers.size()];
        img = new ImageView[integers.size()];
        foundView = new Integer[integers.size()];
        for (int i = 0; i < integers.size(); i++) {
            foundView[i] = -15;
        }


        expandableListViewAdapter = new ExpandableListViewAdapter(this, listDataGroup, listDataChild, integers);

        // setting list adapter
        expandableListView.setAdapter(expandableListViewAdapter);

    }

    private void initListData() {


        // Adding group data

        listDataGroup.add("خانه");
        listDataGroup.add("360 درجه");
        listDataGroup.add("رزرو میز");
        listDataGroup.add("سفارش");
        listDataGroup.add("دسته بندی");

        String[] array;

        List<ExpandableChildModel> alcoholList = new ArrayList<>();
        array = getResources().getStringArray(R.array.string_array_alcohol);
        int i = 0;
        for (String item : array) {
            alcoholList.add(new ExpandableChildModel(item, "" + i));
            i++;
        }

        List<ExpandableChildModel> coffeeList = new ArrayList<>();
        array = getResources().getStringArray(R.array.string_array_coffee);
        int f = 0;
        for (String item : array) {
            coffeeList.add(new ExpandableChildModel(item, "" + f));
            f++;
        }

        List<ExpandableChildModel> emptyList1 = new ArrayList<>();
        List<ExpandableChildModel> emptyList2 = new ArrayList<>();
        List<ExpandableChildModel> emptyList3 = new ArrayList<>();


        // Adding child data
        listDataChild.put(listDataGroup.get(0), emptyList1);
        listDataChild.put(listDataGroup.get(1), emptyList2);
        listDataChild.put(listDataGroup.get(2), alcoholList);
        listDataChild.put(listDataGroup.get(3), coffeeList);
        listDataChild.put(listDataGroup.get(4), emptyList3);


        // notify the adapter
        expandableListViewAdapter.notifyDataSetChanged();
    }


    /*important for paronamr*/
    @Override
    protected void onResume() {
        super.onResume();
        if (mVRLibrary != null)
            mVRLibrary.onResume(this);

        // TODO: 8/26/2019

        if (secendLAyout != null) {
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
    }

    /*important for paronamr*/
    @Override
    protected void onPause() {
        super.onPause();
        if (mVRLibrary != null) {
            mVRLibrary.onPause(this);
        }
    }

    /*important for paronamr*/
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mVRLibrary != null) {
            mVRLibrary.onDestroy();
        }
    }


    /*important for paronamr*/
    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        mVRLibrary.onOrientationChanged(this);
    }

    private void setListViewHeight(ExpandableListView listView,
                                   int group) {
        ExpandableListAdapter listAdapter = listView.getExpandableListAdapter();
        int totalHeight = 0;
        int desiredWidth = View.MeasureSpec.makeMeasureSpec(listView.getWidth(),
                View.MeasureSpec.EXACTLY);
        for (int i = 0; i < listAdapter.getGroupCount(); i++) {
            View groupItem = listAdapter.getGroupView(i, false, null, listView);
            groupItem.measure(desiredWidth, View.MeasureSpec.UNSPECIFIED);

            totalHeight += groupItem.getMeasuredHeight();

            if (((listView.isGroupExpanded(i)) && (i != group))
                    || ((!listView.isGroupExpanded(i)) && (i == group))) {
                for (int j = 0; j < listAdapter.getChildrenCount(i); j++) {
                    View listItem = listAdapter.getChildView(i, j, false, null,
                            listView);
                    listItem.measure(desiredWidth, View.MeasureSpec.UNSPECIFIED);

                    totalHeight += listItem.getMeasuredHeight();

                }
            }
        }

        ViewGroup.LayoutParams params = listView.getLayoutParams();
        int height = totalHeight
                + (listView.getDividerHeight() * (listAdapter.getGroupCount() - 1));
        if (height < 10)
            height = 200;
        params.height = height;
        listView.setLayoutParams(params);
        listView.requestLayout();

    }

    private void GetKindOfStore() {

//        spLoader();
        new didofoodCategoryService(this).getkindoffood(new IApiResult<List<KindOfFood>>() {
            @Override
            public void onResponse(Call<List<KindOfFood>> call, Response<List<KindOfFood>> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    List<KindOfFood> kindOfFoods = response.body();
                    // prepared arraylist and passed it to the Adapter class
                    ArrayList<String> title = new ArrayList<>();
                    ArrayList<String> url = new ArrayList<>();
                    for (int i = 0; i < kindOfFoods.size(); i++) {
                        if (kindOfFoods.get(i).getIconUrl().length() != 0) {
                            title.add(kindOfFoods.get(i).getTitle());
                            url.add(kindOfFoods.get(i).getIconUrl());
                        }
                    }

                    for (int i = 0; i < title.size(); i++) {
                        KindOfFoodList.add(new ProvidersKindOfFoodMainPage("" + i, "" + title.get(i), url.get(i)));
                    }

//
                    kind_food_resturan_recy.setAdapter(kind_foot_adapter = new Kind_foot_Adapter(KindOfFoodList, MainActivity.this));

                    kind_food_resturan_recy.scrollToPosition(DiscountProviders.size() - 1);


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

    private void GetKindOfResturan() {

//        spLoader();
        new didofoodStore(this).get_store_types(new IApiResult<List<KindOfFoodResult>>() {
            @Override
            public void onResponse(Call<List<KindOfFoodResult>> call, Response<List<KindOfFoodResult>> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    List<KindOfFoodResult> kindOfFoods = response.body();


                    // prepared arraylist and passed it to the Adapter class
                    ArrayList<String> title = new ArrayList<>();
                    ArrayList<Integer> id = new ArrayList<>();
                    ArrayList<Integer> uri = new ArrayList<>();
                    for (int i = 0; i < kindOfFoods.size(); i++) {
                        if (kindOfFoods.get(i).getTitle().length() != 0) {
                            title.add(kindOfFoods.get(i).getTitle());
                            id.add(kindOfFoods.get(i).getId());
                            uri.add(R.drawable.ic_cube);
                        }
                    }

//
                    for (int i = 0; i < title.size(); i++) {
                        ProvidersKindOfFood providersKindOfFood = new ProvidersKindOfFood("" + i, "" + title.get(i), uri.get(i));
                        kindOfFoodListResturans.add(providersKindOfFood);
                    }
//
                    kind_resuran_resturan_recy.setAdapter(kind_foot_resturan_Adapter = new Kind_foot_resturan_Adapter(kindOfFoodListResturans, MainActivity.this));

                    kind_resuran_resturan_recy.scrollToPosition(DiscountProviders.size() - 1);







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
//        KindOfFoodList.add(new ProvidersKindOfFood("5", "پیتزا"));
//        KindOfFoodList.add(new ProvidersKindOfFood("5", "سلامت"));
//        KindOfFoodList.add(new ProvidersKindOfFood("5", "رژیمی"));
//        KindOfFoodList.add(new ProvidersKindOfFood("5", "سلامت"));
////                        offer_pelato_progress.setVisibility(View.GONE);
////                        layout_empty_discout.setVisibility(View.GONE);
////                        Segustion_resturan_recy.setVisibility(View.VISIBLE);
//        kind_food_resturan_recy.setAdapter(kind_foot_adapter = new Kind_foot_Adapter(KindOfFoodList, this));
//
//        kind_food_resturan_recy.scrollToPosition(DiscountProviders.size() - 1);
////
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


//    }

    private void newRestaurant() {


        RequestGetStoreList requestGetStoreList = new RequestGetStoreList();
        requestGetStoreList.setGroupCode("newest");
        requestGetStoreList.setPageSize(10);
        requestGetStoreList.setPageNumber(1);

        new didofoodStore(this).get_store_list(requestGetStoreList, new IApiResult<GetStoreListResult>() {
            @Override
            public void onResponse(Call<GetStoreListResult> call, Response<GetStoreListResult> response, boolean Successfull) {
                if (Successfull) {

                    GetStoreListResult body = response.body();
                    List<Store> stores = body.getStores();

                    new_resturan_recy.setVisibility(View.VISIBLE);
                    new_resturan_recy.setAdapter(new_pelatos_in_main_adapter = new Best_pelatos_in_main_Adapter(stores, MainActivity.this));
                    new_resturan_recy.scrollToPosition(stores.size() - 1);

                } else {
                    Log.i("delete_user_avatar", "no1");
                }

            }

            @Override
            public void onFailure() {
//                spLoader.dismiss();

                Log.i("delete_user_avatar", "no2");
            }

            @Override
            public void unableToConnection() {
//                spLoader.dismiss();

                Log.i("delete_user_avatar", "no3");
            }
        });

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
//        DiscountProviders.add(new Providers("ddd", "فست فود دلیشز", "ddd", "فست فود", "dss", "ddd", 44, true, true));
//                        offer_pelato_progress.setVisibility(View.GONE);
//                        layout_empty_discout.setVisibility(View.GONE);
//                        Segustion_resturan_recy.setVisibility(View.VISIBLE);
//        new_resturan_recy.setAdapter(Segustion_adapter = new OfferPelatosInMain_Adapter(DiscountProviders, this));

//        new_resturan_recy.scrollToPosition(DiscountProviders.size() - 1);
//


    }


    //Cast All View
    void SetUpView() {

        best_resturan_recy = findViewById(R.id.best_pelato_recy);
        best_resturan_recy.setNestedScrollingEnabled(false);

        Segustion_resturan_recy = findViewById(R.id.offer_pelato_recy);
        new_resturan_recy = findViewById(R.id.new_resturan_recy);
        kind_food_resturan_recy = findViewById(R.id.kind_foot_recy);
        kind_resuran_resturan_recy = findViewById(R.id.kind_store_recy);

        best_resturan_recy.setLayoutManager(new LinearLayoutManager(MainActivity.this, LinearLayoutManager.HORIZONTAL, false));
        Segustion_resturan_recy.setLayoutManager(new LinearLayoutManager(MainActivity.this, LinearLayoutManager.HORIZONTAL, false));
        new_resturan_recy.setLayoutManager(new LinearLayoutManager(MainActivity.this, LinearLayoutManager.HORIZONTAL, false));
        kind_food_resturan_recy.setLayoutManager(new LinearLayoutManager(MainActivity.this, LinearLayoutManager.HORIZONTAL, false));
        kind_resuran_resturan_recy.setLayoutManager(new LinearLayoutManager(MainActivity.this, LinearLayoutManager.HORIZONTAL, false));
        best_resturan_recy.addOnItemTouchListener(new SpOnItemTouchListener());
        Segustion_resturan_recy.addOnItemTouchListener(new SpOnItemTouchListener());
        new_resturan_recy.addOnItemTouchListener(new SpOnItemTouchListener());
        kind_food_resturan_recy.addOnItemTouchListener(new SpOnItemTouchListener());
        kind_resuran_resturan_recy.addOnItemTouchListener(new SpOnItemTouchListener());
//
//            myToast = new MyToast(MainActivity.this, 2600, Gravity.BOTTOM);
//            typeface = Typeface.createFromAsset(getAssets(), "yekanRegular.ttf");

        ads1 =  secendLAyout.findViewById(R.id.ads1);
        ads2 =  secendLAyout.findViewById(R.id.ads2);
        ads3 =  secendLAyout.findViewById(R.id.ads3);
//        carouselView.setImageListener(imageListener);
//        carouselView.setPageCount(sampleImages.size());



//        Log.i("ddddd"," "+urlAds.get(0));

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

//                    spAnimationUtils.ScaleViewMediume(logo,400);
            }
        }, 1000);
    }

//    ImageListener imageListener = new ImageListener() {
//        @Override
//        public void setImageForPosition(int position, ImageView imageView) {


    //        }
//    };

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


    //متدی جهت گرفتن لیست تمامی رستوران های منتخب
    void GetBestProviders() {

        RequestGetStoreList requestGetStoreList = new RequestGetStoreList();
        requestGetStoreList.setGroupCode("suggestion");
        requestGetStoreList.setPageSize(10);
        requestGetStoreList.setPageNumber(1);

        new didofoodStore(this).get_store_list(requestGetStoreList, new IApiResult<GetStoreListResult>() {
            @Override
            public void onResponse(Call<GetStoreListResult> call, Response<GetStoreListResult> response, boolean Successfull) {
                if (Successfull) {

                    GetStoreListResult body = response.body();
                    List<Store> stores = body.getStores();

                    best_resturan_recy.setVisibility(View.VISIBLE);
                    best_resturan_recy.setAdapter(best_Providers_in_main_adapter = new Best_pelatos_in_main_Adapter(stores, MainActivity.this));
                    best_resturan_recy.scrollToPosition(stores.size() - 1);

                } else {
                    Log.i("delete_user_avatar", "no1");
                }

            }

            @Override
            public void onFailure() {
//                spLoader.dismiss();

                Log.i("delete_user_avatar", "no2");
            }

            @Override
            public void unableToConnection() {
//                spLoader.dismiss();

                Log.i("delete_user_avatar", "no3");
            }
        });

    }

    void GetVrProviders() {

        RequestGetStoreList requestGetStoreList = new RequestGetStoreList();
        requestGetStoreList.setGroupCode("vr");
        requestGetStoreList.setPageSize(10);
        requestGetStoreList.setPageNumber(1);

        new didofoodStore(this).get_store_list(requestGetStoreList, new IApiResult<GetStoreListResult>() {
            @Override
            public void onResponse(Call<GetStoreListResult> call, Response<GetStoreListResult> response, boolean Successfull) {
                if (Successfull) {

                    GetStoreListResult body = response.body();
                    List<Store> stores = body.getStores();
                    List<PagerModel> pagerModels = new ArrayList<>();
                    for (int i = 0; i < stores.size(); i++) {

                        pagerModels.add(new PagerModel(stores.get(i).getLogoUrl(),
                                stores.get(i).getTitle(),
                                stores.get(i).getTypeDescription(),
                                String.valueOf(stores.get(i).getRate()), String.valueOf(stores.get(i).getRate())));

                    }
                    MyPagerAdapter adapterViewPager = new MyPagerAdapter(getSupportFragmentManager());

                    List<Fragment> fragments = new ArrayList<>();
                    //load data for each item of viewpager (content)
                    for (int i = 0; i < pagerModels.size(); i++) {
                        Bundle args = new Bundle();
                        args.putString("img_url", pagerModels.get(i).img_url);
                        args.putString("title", pagerModels.get(i).title);
                        args.putString("sub_title", pagerModels.get(i).sub_title);
                        args.putString("rate", pagerModels.get(i).rate);
                        args.putString("star", pagerModels.get(i).star);
                        fragments.add(0, FoodFragment.newInstance(pagerModels.get(i)));


                        adapterViewPager.pushData(fragments);
                        adapterViewPager.notifyDataSetChanged();
                    }
                    vpPager.setAdapter(adapterViewPager);
                    vpPager.setCurrentItem(adapterViewPager.getCount());


                    // best_resturan_recy.scrollToPosition(stores.size() - 1);

                } else {
                    Log.i("delete_user_avatar", "no1");
                }

            }

            @Override
            public void onFailure() {
//                spLoader.dismiss();

                Log.i("delete_user_avatar", "no2");
            }

            @Override
            public void unableToConnection() {
//                spLoader.dismiss();

                Log.i("delete_user_avatar", "no3");
            }
        });

    }


    void getSegustionProviders() {

        RequestGetStoreList requestGetStoreList = new RequestGetStoreList();
        requestGetStoreList.setGroupCode("popular");
        requestGetStoreList.setPageSize(10);
        requestGetStoreList.setPageNumber(1);

        new didofoodStore(this).get_store_list(requestGetStoreList, new IApiResult<GetStoreListResult>() {
            @Override
            public void onResponse(Call<GetStoreListResult> call, Response<GetStoreListResult> response, boolean Successfull) {
                if (Successfull) {

                    GetStoreListResult body = response.body();
                    List<Store> stores = body.getStores();

                    Segustion_resturan_recy.setAdapter(Segustion_adapter = new Best_pelatos_in_main_Adapter(stores, MainActivity.this));
                    Segustion_resturan_recy.scrollToPosition(stores.size() - 1);
//
                } else {
                    Log.i("delete_user_avatar", "no1");
                }

            }

            @Override
            public void onFailure() {
//                spLoader.dismiss();

                Log.i("delete_user_avatar", "no2");
            }

            @Override
            public void unableToConnection() {
//                spLoader.dismiss();

                Log.i("delete_user_avatar", "no3");
            }
        });


    }


    private void setImageSlider() {

        HashMap<String, String> url_maps = new HashMap<String, String>();
        url_maps.put("Hannibal", "http://cdn3.nflximg.net/images/3093/2043093.jpg");
        url_maps.put("Big Bang Theory", "http://cdn3.nflximg.net/images/3093/2043093.jpg");
        url_maps.put("House of Cards", "http://cdn3.nflximg.net/images/3093/2043093.jpg");
        url_maps.put("Game of Thrones", "http://cdn3.nflximg.net/images/3093/2043093.jpg");

        for (String name : url_maps.keySet()) {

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
//        mDemoSlider.setPresetTransformer(SliderLayout.Transformer.Accordion);
//        mDemoSlider.setPresetIndicator(SliderLayout.PresetIndicators.Center_Bottom);
//        mDemoSlider.setCustomAnimation(new DescriptionAnimation());
//        mDemoSlider.setDuration(4000);
//        mDemoSlider.addOnPageChangeListener(this);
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
        RequestgetAdsBannersSlider requestgetAdsBannersSlider = new RequestgetAdsBannersSlider();

        List<String> codes = new ArrayList<>();
        codes.add("ads1");
        codes.add("ads2");
        codes.add("ads3");

        requestgetAdsBannersSlider.setCodes(codes);

        new didoAdsBanners(this).get_ads_banners(requestgetAdsBannersSlider,new IApiResult<List<GetAdsBannersSliderResult>>() {
            @Override
            public void onResponse(Call<List<GetAdsBannersSliderResult>> call, Response<List<GetAdsBannersSliderResult>> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    List<GetAdsBannersSliderResult> kindOfFoods = response.body();

//                    for(int i=0;i<kindOfFoods.size();i++){
//                        urlAds.set(i,kindOfFoods.get(i).getFileUrl());
//                    }
                    if(kindOfFoods.get(0)!=null){
                        urlAds1 = kindOfFoods.get(0).getFileUrl();
                        Glide.with(MainActivity.this).load(urlAds1).into(ads1);
                    }

                    if(kindOfFoods.get(1)!=null) {
                        urlAds2 = kindOfFoods.get(1).getFileUrl();
                        Glide.with(MainActivity.this).load(urlAds2).into(ads2);

                    }


//                    Glide.with(MainActivity.this).load(urlAds3).into(ads3);
//                    if(kindOfFoods.get(2)!=null) {
//                        urlAds3 = kindOfFoods.get(2).getFileUrl();
//                    }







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


    private void getNotificationCount() {
//        spLoader();
        try {

            new didfoodNotificationService(this).getNotificationCount(new IApiResult<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response, boolean Successfull) {
                    if (Successfull) {
//                    spLoader.dismiss();


                        Log.i("getDocsCategoriesList", "yes");
                        String notification_count = response.body();
                        notification_count_tv.setText(notification_count + "");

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
        } catch (Exception e) {

        }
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
//                        getSegustionProviders();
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
