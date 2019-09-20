package co.silverpath.didofood;

import android.app.Dialog;
import android.app.ProgressDialog;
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
import com.daimajia.slider.library.Tricks.ViewPagerEx;
import com.nirhart.parallaxscroll.views.ParallaxScrollView;
import com.psoffritti.slidingpanel.SlidingPanel;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import co.silverpath.didofood.Activity.NotificationListActivity;
import co.silverpath.didofood.amir.adapter.Best_pelatos_in_main_Adapter;
import co.silverpath.didofood.amir.adapter.Kind_foot_Adapter;
import co.silverpath.didofood.amir.adapter.Kind_foot_resturan_Adapter;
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
    CardView shop_cart, notification_card;
    Boolean is_shaking_eanbled = false;
    LinearLayout row_1;
    String[] vr_url;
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

    String[] type_of_view ;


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

    List<ProvidersKindOfFood> kindOfFoodListResturans = new ArrayList<>();
    ///
    String urlAds1 = "";
    String urlAds2 = "";
    String urlAds3 = "";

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
        close_btn = findViewById(R.id.close_btn);
        row_1 = findViewById(R.id.row_1);

        notification_rv = findViewById(R.id.notification_rv);
        notification_card = findViewById(R.id.notification_card);

        vpPager = findViewById(R.id.viewpager_main);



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

        shop_cart.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ShopCartActivity.class);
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
        shakeEvent();
        hideView();
        loadMenu();
        GetVrProviders();


    }

    public void second() {

        /*second activty find and code should came here*/

        find2();
        CurvedBottomNavigationView customView1 = findViewById(R.id.customBottomBar);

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


        SetUpView();
        Change_Status_Bar_Color();

        SharedPreference.getInstance().setIsLogin(true);
        SharedPreference.getInstance().setAccessToken("CfDJ8E5pEu-PXUJGvRbjX3r64wEEYupSR0sr4dM26ifTdi5o2slYpnpX3kd4r7A1TGAp-Flcq7tuCeuZzDvs6cLUmI8FFOBp0I1uW9SK9k8uHI7wrAN5QHWPk0WjX5tlzv-tGPy0IPY9UlI2SM-jxpE4VBZmR8clYZFtR10k-zpcIsN316jX6QxpEw8_cAU_TVgF75VclDwF-AYlZzrYcDCptO70sTQZ2mHH3Otyl2WYv2mD3La-ZeKDxqHjWi7Bg9i5fvvPrKZTY6tjJv-XB2pMsGYd5-77YJ_zNdhvmM5RymyjaQ_1eqOkse2tYtwX29uGYCccz2fxVEE06paiZo8b3e2diOS1XGEjGjbfMd1czssZnx0fCHTDO3k3ZD6XzoVlUkhDuPQT6-P_xZSFX-hXLzBnBK6RCgsGQmdEYSxf-KAauJfUkhd_Hg3gUX4zwoCWGpiVsAf354jsBdfEpBIIpvfEfp-EdF_tG1jcKZUZWIEmzS539mxbO0QR3-ReLcJMtBabg9_E17coDdG-AMRslbUlERDDga9vIR99qUgp3zv8ObE1v9Dz7xb3oa-dY0lemapHxzaDBic4Rov_3IH3UohNXUt_nKOALZxGjH3RyjQ9ZRYMOqC2qGSI9gxbZUYa44tSt9aY2f_P8L4WryVeAZ4CR_qbW2bur6ib-9vSPgcJSU8nzXlpuw2mSHCZ0a35Ew");
        if (isNetworkAvailable()) {

//                if (SharedPreference.getInstance().getIsLogin()) {
//                    getUserInfo();
//                }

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

        }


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

        new didofoodCategoryService(this).getkindoffood(new IApiResult<List<KindOfFood>>() {
            @Override
            public void onResponse(Call<List<KindOfFood>> call, Response<List<KindOfFood>> response, boolean Successfull) {
                if (Successfull) {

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
                }
            }

            @Override
            public void onFailure() {

            }

            @Override
            public void unableToConnection() {
            }
        });
    }

    private void GetKindOfResturan() {

        new didofoodStore(this).get_store_types(new IApiResult<List<KindOfFoodResult>>() {
            @Override
            public void onResponse(Call<List<KindOfFoodResult>> call, Response<List<KindOfFoodResult>> response, boolean Successfull) {
                if (Successfull) {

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

                    for (int i = 0; i < title.size(); i++) {
                        ProvidersKindOfFood providersKindOfFood = new ProvidersKindOfFood("" + i, "" + title.get(i), uri.get(i));
                        kindOfFoodListResturans.add(providersKindOfFood);
                    }
                    kind_resuran_resturan_recy.setAdapter(kind_foot_resturan_Adapter = new Kind_foot_resturan_Adapter(kindOfFoodListResturans, MainActivity.this));
                    kind_resuran_resturan_recy.scrollToPosition(DiscountProviders.size() - 1);


                } else {

                }
            }

            @Override
            public void onFailure() {

            }

            @Override
            public void unableToConnection() {

            }
        });
    }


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

        ads1 = secendLAyout.findViewById(R.id.ads1);
        ads2 = secendLAyout.findViewById(R.id.ads2);
        ads3 = secendLAyout.findViewById(R.id.ads3);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

            }
        }, 1000);
    }


    //برای گرفتن نام دیوایس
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
                }

            }

            @Override
            public void onFailure() {
            }

            @Override
            public void unableToConnection() {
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

                    vr_url = new String[stores.size()];

                    List<PagerModel> pagerModels = new ArrayList<>();
                    ProgressDialog progressBar;
                    progressBar = new ProgressDialog(MainActivity.this);
                    progressBar.setMax(100);
                    progressBar.setTitle("لطفا کمی صبر کنید...");
                    progressBar.setProgress(0);

                    /*set padding */
                    int pagerPadding = 80;
                    vpPager.setClipToPadding(false);
                    vpPager.setPadding(pagerPadding, 0, pagerPadding, 0);
                    vpPager.setPageMargin(30);

                    type_of_view = new String[stores.size()];


                    for (int i = 0; i < stores.size(); i++) {
                        // TODO: 9/15/2019 get type from stores.getType ;
                        String type = String.valueOf(stores.get(i).getVrUrlFileType());
                        type_of_view[i] = type;
                        String[] split = stores.get(i).getVrUrl().split("/");
                        String local_type ="";
                        if(type.equals("1"))
                        {
                            local_type="mp4";
                        }else {
                            local_type="jpeg";
                        }
                        String fileName = split[split.length-1].replace("?cat=db","");
                        File file = new File(Environment.getExternalStorageDirectory().toString() + "/didofood/" + fileName + "." + type);
                        if (file.exists()) {
                            vr_url[i] = new File(Environment.getExternalStorageDirectory().toString() + "/didofood/" + fileName + "." + type).toString();
                        } else {
                            progressBar.show();
                            int finalI = i;
                            DownloadFileFromURL downloadFileFromURL = new DownloadFileFromURL(MainActivity.this, stores.get(i).getVrUrl(), "mp4", new DownloadFileFromURL.PostDownload() {
                                @Override
                                public void downloadDone(String fd) {
                                    vr_url[finalI] = fd;
                                    if(finalI == stores.size())
                                    {
                                        progressBar.dismiss();
                                    }
                                }
                            });
                            downloadFileFromURL.Execute();
                        }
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




                    vpPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
                        @Override
                        public void onPageScrolled(int i, float v, int i1) {
                            if (!run_once) {
                                if(type_of_view[i].equals("")) {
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
                                }else {
                                    ImageView imageView = new ImageView(MainActivity.this);
                                    imageView.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
                                    gl.removeAllViews();
                                    Glide.with(MainActivity.this).asBitmap().load(vr_url[i]).into(imageView);
                                    gl.addView(imageView);
                                }

                                run_once = true;
                            }

                        }

                        @Override
                        public void onPageSelected(int i) {
                            if(type_of_view[i].equals("1")) {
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
                            }else {
                                ImageView imageView = new ImageView(MainActivity.this);
                                imageView.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
                                gl.removeAllViews();
                                Glide.with(MainActivity.this).asBitmap().load(vr_url[i]).into(imageView);
                                gl.addView(imageView);
                            }
                        }

                        @Override
                        public void onPageScrollStateChanged(int i) {
                            //parnoram background in viewpager

                        }
                    });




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
                } else {

                }

            }

            @Override
            public void onFailure() {
            }

            @Override
            public void unableToConnection() {
            }
        });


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


    //گرفتن عکس های اسلایدر بالای صفحه
    private void GetImagesSlider() {
        //test
        RequestgetAdsBannersSlider requestgetAdsBannersSlider = new RequestgetAdsBannersSlider();

        List<String> codes = new ArrayList<>();
        codes.add("ads1");
        codes.add("ads2");
        codes.add("ads3");

        requestgetAdsBannersSlider.setCodes(codes);

        new didoAdsBanners(this).get_ads_banners(requestgetAdsBannersSlider, new IApiResult<List<GetAdsBannersSliderResult>>() {
            @Override
            public void onResponse(Call<List<GetAdsBannersSliderResult>> call, Response<List<GetAdsBannersSliderResult>> response, boolean Successfull) {
                if (Successfull) {


                    List<GetAdsBannersSliderResult> kindOfFoods = response.body();

                    if (kindOfFoods.get(0) != null) {
                        urlAds1 = kindOfFoods.get(0).getFileUrl();
                        Glide.with(MainActivity.this).load(urlAds1).into(ads1);
                    }

                    if (kindOfFoods.get(1) != null) {
                        urlAds2 = kindOfFoods.get(1).getFileUrl();
                        Glide.with(MainActivity.this).load(urlAds2).into(ads2);

                    }

                } else {

                }
            }

            @Override
            public void onFailure() {

            }

            @Override
            public void unableToConnection() {

            }
        });


    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {


            default:
                return;

        }
    }


    @Override
    public void onBackPressed() {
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


    //check internet
    private boolean isNetworkAvailable() {
        ConnectivityManager connectivityManager
                = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }


    private void getNotificationCount() {

        try {

            new didfoodNotificationService(this).getNotificationCount(new IApiResult<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response, boolean Successfull) {
                    if (Successfull) {


                        String notification_count = response.body();
                        notification_count_tv.setText(notification_count + "");

                    } else {

                    }
                }

                @Override
                public void onFailure() {

                }

                @Override
                public void unableToConnection() {


                }
            });
        } catch (Exception e) {

        }
    }


    @Override
    public void onNetworkConnectionChanged(boolean isConnected) {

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
                            return;
                        } else {
                            return;
                        }


                    } else {
                        p++;
                    }

                } while (p <= url_images.size());

            } else {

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
