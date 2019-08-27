package co.silverpath.didofood;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.RotateAnimation;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.asha.vrlib.MDVRLibrary;
import com.psoffritti.slidingpanel.SlidingPanel;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import co.silverpath.didofood.utils.OnSwipeTouchListener;
import co.silverpath.didofood.utils.ShakeListener;

public class MainActivity extends AppCompatActivity {

    LinearLayout shaking;
    private MDVRLibrary mVRLibrary;
    MediaPlayerWrapper mMediaPlayerWrapper = new MediaPlayerWrapper();
    LinearLayout gl;
    CurvedBottomNavigationView customView1;

    int once = 0;

    CardView shop_cart;

    Boolean is_shaking_eanbled = false;

    LinearLayout row_1;


    /*menu*/
    RelativeLayout menu;
    ImageView threedot, menu_icon;
    ViewGroup _root;
    SlidingPanel slidingPanel;
    View sliding_view;
    CardView menu_card;


    Boolean menu_state = false;
    ViewPager vpPager;

    /*end menu*/


    /*second menu in another layout*/

    private ExpandableListView expandableListView;

    private ExpandableListViewAdapter expandableListViewAdapter;

    private List<String> listDataGroup;

    private HashMap<String, List<ExpandableChildModel>> listDataChild;

    int last_pos = -1;
    //should be more if you add more item to menu
    TextView[] tv = null;
    ImageView[] img = null;
    Integer[] foundView = null;
    int current_position = -1;

    /*end of second menu*/


    Boolean first = false;
    CardView close_btn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        //all method should be in this void
        first();


    }

    public void viewPagerSetup() {
        vpPager = findViewById(R.id.viewpager_main);
        List<PagerModel> pagerModels = new ArrayList<>();
        pagerModels.add(new PagerModel("https://i.ibb.co/TT8ThbJ/burger.png", "فست فود دلیشتز 1", "فست فود", "4.5", "4.5"));
        pagerModels.add(new PagerModel("https://i.ibb.co/TT8ThbJ/burger.png", "فست فود دلیشتز 1", "فست فود", "4.5", "4.5"));
        pagerModels.add(new PagerModel("https://i.ibb.co/TT8ThbJ/burger.png", "فست فود دلیشتز 1", "فست فود", "4.5", "4.5"));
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

        int pagerPadding = 80;
        vpPager.setClipToPadding(false);
        vpPager.setPadding(pagerPadding, 0, pagerPadding, 0);
        vpPager.setPageMargin(30);
        vpPager.setAdapter(adapterViewPager);
        vpPager.setCurrentItem(adapterViewPager.getCount());


        vpPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int i, float v, int i1) {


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

        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                vpPager.setCurrentItem(0);
            }
        }, 5000);
    }


    public void find() {
        shaking = findViewById(R.id.shaking);
        gl = findViewById(R.id.gl);



        /*menu*/

        menu = findViewById(R.id.menu);
        threedot = findViewById(R.id.threedot);
        _root = findViewById(R.id.linear);
        slidingPanel = findViewById(R.id.sliding_panel);
        sliding_view = findViewById(R.id.sliding_view);
        menu_card = findViewById(R.id.img);


        menu_icon = findViewById(R.id.menu_icon);

        shop_cart = findViewById(R.id.shop_cart);


        shop_cart.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ShopCartActivity.class);
            startActivity(intent);
        });

        close_btn = findViewById(R.id.close_btn);
        row_1 = findViewById(R.id.row_1);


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
        customView1 = findViewById(R.id.);

        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 150);
        params.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM);
        customView1.setLayoutParams(params);
        customView1.inflateMenu(R.menu.menu);
        customView1.setSelectedItemId(R.id.action_schedules);

        _root.addView(customView1);

        menu.setOnClickListener(v -> {
            startAnimation(menu);

            LayoutInflater inflator = getLayoutInflater();
            View view = inflator.inflate(R.layout.page_main, null, false);
            view.startAnimation(AnimationUtils.loadAnimation(this, R.anim.up));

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
    }

    /*important for paronamr*/
    @Override
    protected void onPause() {
        super.onPause();
        mVRLibrary.onPause(this);
    }

    /*important for paronamr*/
    @Override
    protected void onDestroy() {
        super.onDestroy();
        mVRLibrary.onDestroy();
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

}
