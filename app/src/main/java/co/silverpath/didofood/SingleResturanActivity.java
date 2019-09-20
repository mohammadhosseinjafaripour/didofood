package co.silverpath.didofood;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.NumberPicker;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.asha.vrlib.MDVRLibrary;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.google.android.material.appbar.AppBarLayout;

import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import co.silverpath.didofood.api.models.request.GetStoreDetail;
import co.silverpath.didofood.api.models.request.WorkingHour;
import co.silverpath.didofood.api.models.result.getStoreServicesList;
import co.silverpath.didofood.api.services.IApiResult;
import co.silverpath.didofood.api.services.didoResturantFoodList;
import co.silverpath.didofood.api.services.didofoodStore;
import co.silverpath.didofood.utils.ColorAnimator;
import co.silverpath.didofood.utils.Utils;
import es.dmoral.toasty.Toasty;
import ir.mirrajabi.persiancalendar.PersianCalendarView;
import ir.mirrajabi.persiancalendar.core.PersianCalendarHandler;
import ir.mirrajabi.persiancalendar.core.models.PersianDate;
import pl.rjuszczyk.panorama.viewer.PanoramaGLSurfaceView;
import retrofit2.Call;
import retrofit2.Response;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

import static co.silverpath.didofood.AppBarStateChangeListener.State.COLLAPSED;
import static co.silverpath.didofood.AppBarStateChangeListener.State.EXPANDED;

public class SingleResturanActivity extends AppCompatActivity {

    RecyclerView side;
    ListView main;
    TextView position;
    HashMap<Integer, Integer> positions = new HashMap<>();
    HashMap<Integer, String> hash = new HashMap<>();
    List<sideModel> sideModels;
    AppBarLayout collapsing_toolbar_appbarlayout;
    ImageView back, threedot, like;
    CurvedBottomNavigationView curvedBottomNavigationView;
    LinearLayout reserve, order;
    View order_line, reserve_line;
    String type_to_show;/*panorama or 360 video*/

    PanoramaGLSurfaceView panorama;
    GLSurfaceView glSurfaceView;
    String url;
    RelativeLayout relative_order;
    int offset = 0;

    private MDVRLibrary mVRLibrary;
    MediaPlayerWrapper mMediaPlayerWrapper = new MediaPlayerWrapper();
    LinearLayout reserve_full_tab, order_full_tab;

    private int mLastFirstVisibleItem;

    public Boolean description_view = false;

    RatingBar ratingBar;
    TextView res_rate, res_title, res_content, price_to_send;
    ImageView res_img;

    /*reserve_tab*/

    Button information, tables, comments, information2, tables2, comments2;
    Boolean flag_info = false, flag_tables = true, flag_comments = false;
    Boolean flag_info2 = false, flag_tables2 = true, flag_comments2 = false;
    int animation_time = 200;
    LinearLayout tables_linear, information_linear, opinion_linear;
    LinearLayout tables_linear2, information_linear2, opinion_linear2;
    ImageView prev, next, decrease, increase;
    TextView dayofyear, reservation_count;
    PersianCalendarView persian_calendar;
    PersianCalendarHandler calendar;
    String selected_user = "1";
    Animation anim;
    Toolbar collapsing_toolbar;

    int margin_bottom = 0;

    Boolean is_collapsed = false;

    List<ReserveModel> reserveModels = new ArrayList<>();

    @Override

    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_single_resturan);
        find();
        init();
        loadMenu();
        Listener();
        preparesideRecyclerView();
        prepareMainRecyclerView();

        /*reserve tab*/
        prepareRecyclerView();
        prepareNumeric();
        prepareCalendar();
        prepareOpinionRecyclerView();
        timeDeIncrease();

        setFont(SingleResturanActivity.this, curvedBottomNavigationView);


        Utils utils = new Utils();
        utils.payResultAlert(SingleResturanActivity.this, false, null);

        GetRestaurantFood("1");
        getStoreDetails("1");


    }

    public void loadMenu() {

        ColorStateList textColorStates = new ColorStateList(
                new int[][]{
                        new int[]{-android.R.attr.state_checked},
                        new int[]{android.R.attr.state_checked}
                },
                new int[]{
                        Color.parseColor("#a4a4a4"),
                        Color.parseColor("#292f54")
                });

        curvedBottomNavigationView.inflateMenu(R.menu.menu_single);
        curvedBottomNavigationView.setSelectedItemId(R.id.reserve);
        curvedBottomNavigationView.setItemTextColor(textColorStates);
        curvedBottomNavigationView.setOnNavigationItemSelectedListener(menuItem -> {
            ViewGroup.MarginLayoutParams params;
            switch (menuItem.getItemId()) {
                case R.id.reserve:
                    Toast.makeText(SingleResturanActivity.this, "reseve", Toast.LENGTH_SHORT).show();
                    order.setVisibility(View.GONE);
                    reserve.setVisibility(View.VISIBLE);
                    reserve_line.setVisibility(View.VISIBLE);
                    order_line.setVisibility(View.INVISIBLE);
                    reserve_full_tab.setVisibility(View.VISIBLE);
                    relative_order.setVisibility(View.VISIBLE);
                    order_full_tab.setVisibility(View.GONE);
                    params = (ViewGroup.MarginLayoutParams) collapsing_toolbar.getLayoutParams();
                    if (margin_bottom == 0) {
                        margin_bottom = params.bottomMargin;
                    }
                    params.setMargins(params.leftMargin, params.topMargin, params.topMargin, margin_bottom);
                    expand();
                    is_collapsed = true;
                    collapsing_toolbar.setLayoutParams(params);
                    tables.performClick();
                    break;
                case R.id.order:
                    Toast.makeText(SingleResturanActivity.this, "order", Toast.LENGTH_SHORT).show();
                    order.setVisibility(View.VISIBLE);
                    reserve.setVisibility(View.GONE);
                    reserve_line.setVisibility(View.INVISIBLE);
                    order_line.setVisibility(View.VISIBLE);
                    reserve_full_tab.setVisibility(View.GONE);
                    order_full_tab.setVisibility(View.VISIBLE);
                    params = (ViewGroup.MarginLayoutParams) collapsing_toolbar.getLayoutParams();
                    margin_bottom = params.bottomMargin;
                    params.setMargins(params.leftMargin, params.topMargin, params.topMargin, margin_bottom);
                    collapsing_toolbar.setLayoutParams(params);
                    expand();
                    is_collapsed = true;
                    break;
            }
            return true;
        });
    }

    public void init() {
        anim = AnimationUtils.loadAnimation(this, R.anim.scale);
        type_to_show = "panorama";
        url = "https://images.all-free-download.com/images/graphiclarge/boston_panorama_516937.jpg";

        if (type_to_show.equals("panorama")) {
            panorama.setVisibility(View.VISIBLE);
            glSurfaceView.setVisibility(View.GONE);
            panorama.onResume();
            Glide.with(SingleResturanActivity.this).asBitmap().load(url).into(new SimpleTarget<Bitmap>() {
                @Override
                public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                    panorama.setPanoramaBitmap(resource);
                }
            });
        } else {
            panorama.setVisibility(View.GONE);
            glSurfaceView.setVisibility(View.VISIBLE);
            mMediaPlayerWrapper = new MediaPlayerWrapper();
            Uri uri = Uri.fromFile(new File(Environment.getExternalStorageDirectory().getPath() + "/test/demo_video.mp4"));
            initVRLibrary(uri, glSurfaceView);
            mMediaPlayerWrapper.init();

        }

    }

    public void Listener() {

        collapsing_toolbar_appbarlayout.addOnOffsetChangedListener(new AppBarStateChangeListener() {
            @Override
            public void onStateChanged(AppBarLayout appBarLayout, State state, int offset) {
                if (state == COLLAPSED) {
                    back.setColorFilter(getResources().getColor(android.R.color.black), PorterDuff.Mode.SRC_IN);
                    threedot.setColorFilter(getResources().getColor(android.R.color.black), PorterDuff.Mode.SRC_IN);
                    like.setColorFilter(getResources().getColor(android.R.color.black), PorterDuff.Mode.SRC_IN);
                    // card_on_scroll.setCardBackgroundColor(getResources().getColor(R.color.white));
                    is_collapsed = true;
                } else if (state == EXPANDED) {
                    back.setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_IN);
                    threedot.setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_IN);
                    like.setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_IN);
                    // card_on_scroll.setCardBackgroundColor(getResources().getColor(R.color.transparent));
                    is_collapsed = false;
                }
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
                params.setMargins(params.leftMargin, params.topMargin, params.rightMargin, 400);
                tables_linear.setLayoutParams(params);
                information_linear.setLayoutParams(params);
                opinion_linear.setLayoutParams(params);


               /* if (offset == 0) {
                    findViewById(R.id.view_to_hide).animate().alpha(1.0f).setDuration(500);
                } else {
                    findViewById(R.id.view_to_hide).animate().alpha(0.0f).setDuration(500);
                }*/

                double percentage = (double) Math.abs(offset) / collapsing_toolbar_appbarlayout.getHeight();
               /* if (percentage > 0.03) {
                    findViewById(R.id.view_to_hide).animate().alpha(0.0f).setDuration(500);

                } else {
                    findViewById(R.id.view_to_hide).animate().alpha(1.0f).setDuration(500);

                }*/
                Toast.makeText(SingleResturanActivity.this, "" + percentage, Toast.LENGTH_SHORT).show();


            }
        });

        information.setOnClickListener(v -> {
            informationAnimation(v);
            if (flag_info) {
                information_linear.setVisibility(View.VISIBLE);
                tables_linear.setVisibility(View.GONE);
                opinion_linear.setVisibility(View.GONE);
            }

        });
        tables.setOnClickListener(v -> {
            tablesAnimation(v);
            if (flag_tables) {
                tables_linear.setVisibility(View.VISIBLE);
                information_linear.setVisibility(View.GONE);
                opinion_linear.setVisibility(View.GONE);
            }
        });
        comments.setOnClickListener(v -> {
            commentsAnimation(v);
            if (flag_comments) {
                information_linear.setVisibility(View.GONE);
                tables_linear.setVisibility(View.GONE);
                opinion_linear.setVisibility(View.VISIBLE);
            }
        });

        information2.setOnClickListener(v -> {
            informationAnimation2(v);
            if (flag_info2) {
                information_linear2.setVisibility(View.VISIBLE);
                tables_linear2.setVisibility(View.GONE);
                opinion_linear2.setVisibility(View.GONE);
            }


        });
        tables2.setOnClickListener(v -> {
            tablesAnimation2(v);
            if (flag_tables2) {
                tables_linear2.setVisibility(View.VISIBLE);
                information_linear2.setVisibility(View.GONE);
                opinion_linear2.setVisibility(View.GONE);
            }
        });
        comments2.setOnClickListener(v -> {
            commentsAnimation2(v);
            if (flag_comments2) {
                information_linear2.setVisibility(View.GONE);
                tables_linear2.setVisibility(View.GONE);
                opinion_linear2.setVisibility(View.VISIBLE);
            }
        });
        back.setOnClickListener(v -> {
            finish();
        });
        like.setOnClickListener(v -> {

        });

    }

    public void find() {
        collapsing_toolbar_appbarlayout = findViewById(R.id.collapsing_toolbar_appbarlayout);
        back = findViewById(R.id.back);
        threedot = findViewById(R.id.threedot);
        like = findViewById(R.id.like);
        curvedBottomNavigationView = findViewById(R.id.customBottomBar);
        reserve = findViewById(R.id.reserve_linear);
        order = findViewById(R.id.order_linear);
        reserve_line = findViewById(R.id.reserve_line);
        order_line = findViewById(R.id.order_line);
        panorama = findViewById(R.id.panorama);
        glSurfaceView = findViewById(R.id.glSurfaceView);
        relative_order = findViewById(R.id.relative_order);
        /*reserve tab*/
        information = findViewById(R.id.information);
        tables = findViewById(R.id.tables);
        comments = findViewById(R.id.comments);

        information_linear = findViewById(R.id.information_linear);
        tables_linear = findViewById(R.id.tables_linear);
        opinion_linear = findViewById(R.id.opinion_linear);


        information2 = findViewById(R.id.information2);
        tables2 = findViewById(R.id.tables2);
        comments2 = findViewById(R.id.comments2);

        information_linear2 = findViewById(R.id.information_linear2);
        tables_linear2 = findViewById(R.id.menu_linear);
        opinion_linear2 = findViewById(R.id.opinion_linear2);

        next = findViewById(R.id.next);
        prev = findViewById(R.id.prev);
        dayofyear = findViewById(R.id.dayofyear);

        persian_calendar = findViewById(R.id.persian_calendar);

        decrease = findViewById(R.id.decrease);
        increase = findViewById(R.id.increase);
        reservation_count = findViewById(R.id.reservation_count);
        reserve_full_tab = findViewById(R.id.reserve_full_tab);
        order_full_tab = findViewById(R.id.order_full_tab);
        collapsing_toolbar = findViewById(R.id.collapsing_toolbar);


        ratingBar = findViewById(R.id.rating);
        res_rate = findViewById(R.id.res_rate);
        res_title = findViewById(R.id.res_title);
        res_img = findViewById(R.id.res_img);
        res_content = findViewById(R.id.content);
        price_to_send = findViewById(R.id.price_to_send);


    }

    private void initVRLibrary(final Uri uri, GLSurfaceView glSurfaceView) {
        // new instance
        mVRLibrary = null;
        mMediaPlayerWrapper = new MediaPlayerWrapper();
        mVRLibrary = MDVRLibrary.with(SingleResturanActivity.this)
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

    protected void onResume() {
        super.onResume();
        if (mVRLibrary != null)
            mVRLibrary.onResume(this);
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


    public void preparesideRecyclerView() {
        side = findViewById(R.id.side);
        sideModels = new ArrayList<>();
        /*temp data*/
        sideModels.add(new sideModel(R.drawable.ic_360));
        sideModels.add(new sideModel(R.drawable.ic_360));
        sideModels.add(new sideModel(R.drawable.ic_360));
        sideModels.add(new sideModel(R.drawable.ic_360));

        side.setLayoutManager(new LinearLayoutManager(this));
        ResturantsideRecyclerViewAdapter adapter = new ResturantsideRecyclerViewAdapter(this, sideModels);
        ViewCompat.setNestedScrollingEnabled(side, true);
        adapter.setClickListener((view, position) -> {
            //main.smoothScrollToPosition(positions.get(position));
            main.smoothScrollToPosition(positions.get(position));
            Config.row_index = position;
            adapter.notifyDataSetChanged();
        });
        side.getRecycledViewPool().setMaxRecycledViews(1, 0);

        side.setAdapter(adapter);
        Config.side = side;


    }

    public void prepareMainRecyclerView() {
        main = findViewById(R.id.main);
        List<RestaurantMainModel> restaurantMainModels = new ArrayList<>();

       /* main.setLayoutManager(new LinearLayoutManagerWithSmoothScroller(SingleResturanActivity.this));
        main.setHasFixedSize(true);
        main.setItemViewCacheSize(20);
        main.setDrawingCacheEnabled(true);
        main.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);
*/


        /*temp data*/
        restaurantMainModels.add(new RestaurantMainModel("خورشت", "https://i.ibb.co/V3jhn8q/serving-dish-2.png", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));

        restaurantMainModels.add(new RestaurantMainModel("", "", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));


        restaurantMainModels.add(new RestaurantMainModel("", "", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));


        restaurantMainModels.add(new RestaurantMainModel("", "", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));


        restaurantMainModels.add(new RestaurantMainModel("چلوکباب", "https://i.ibb.co/V3jhn8q/serving-dish-2.png", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));


        restaurantMainModels.add(new RestaurantMainModel("", "", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));


        restaurantMainModels.add(new RestaurantMainModel("", "", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));


        restaurantMainModels.add(new RestaurantMainModel("", "", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));


        restaurantMainModels.add(new RestaurantMainModel("چلوکباب", "https://i.ibb.co/V3jhn8q/serving-dish-2.png", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));


        restaurantMainModels.add(new RestaurantMainModel("", "", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));


        restaurantMainModels.add(new RestaurantMainModel("", "", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));


        restaurantMainModels.add(new RestaurantMainModel("", "", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));


        restaurantMainModels.add(new RestaurantMainModel("خورشت", "https://i.ibb.co/V3jhn8q/serving-dish-2.png", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));

        restaurantMainModels.add(new RestaurantMainModel("", "", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));


        restaurantMainModels.add(new RestaurantMainModel("", "", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));


        restaurantMainModels.add(new RestaurantMainModel("", "", "قرمه سبزی",
                "به همراه برنج و انواع سبزیجات که برای بدن مفید است", " ۲۲,۰۰۰ تومان"));


        int pos = 0;
        for (int i = 0; i < restaurantMainModels.size(); i++) {
            if (restaurantMainModels.get(i).getMain_title().length() != 0) {
                positions.put(pos, i);
                pos++;
            }
        }


        hash.put(0, "0");
        hash.put(1, "0");
        hash.put(2, "0");
        hash.put(3, "0");
        hash.put(4, "1");
        hash.put(5, "1");
        hash.put(6, "1");
        hash.put(7, "1");
        hash.put(8, "2");
        hash.put(9, "2");
        hash.put(10, "2");
        hash.put(11, "2");
        hash.put(12, "3");
        hash.put(13, "3");
        hash.put(14, "3");
        hash.put(15, "3");






       /* RestaurantMainRecyclerViewAdapter adapter = new RestaurantMainRecyclerViewAdapter(SingleResturanActivity.this, restaurantMainModels);
        adapter.setClickListener((view, position) -> {

        });*/
        //main.getRecycledViewPool().setMaxRecycledViews(1, 0);
//        main.setAdapter(adapter);


        ListAdapter customAdapter = new ListAdapter(this, R.layout.resturant_model, restaurantMainModels);
        ViewCompat.setNestedScrollingEnabled(main, true);
        main.setNestedScrollingEnabled(true);
        main.startNestedScroll(View.OVER_SCROLL_ALWAYS);


        main.setAdapter(customAdapter);


        main.setOnScrollListener(new AbsListView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(AbsListView view, int scrollState) {
//                int position = view.getChildAt(0).getVerticalScrollbarPosition();
                int position = main.getFirstVisiblePosition() + 3;

//                Toast.makeText(SingleResturanActivity.this, "we are in place " + positions.get(Integer.parseInt(hash.get(position))) + " hash = " + hash.get(position), Toast.LENGTH_SHORT).show();

                for (int i = 0; i < sideModels.size(); i++) {
                    ImageViewCompat.setImageTintList(Config.img[i], ColorStateList.valueOf(getResources().getColor(R.color.gray_res)));
                }
                ImageViewCompat.setImageTintList(Config.img[Integer.parseInt(hash.get(position))], ColorStateList.valueOf(getResources().getColor(R.color.yellow)));
            }

            @Override
            public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
                if (mLastFirstVisibleItem < firstVisibleItem) {
                    Log.i("SCROLLING DOWN", "TRUE");

                    relative_order.setVisibility(View.GONE);


                }
                if (mLastFirstVisibleItem > firstVisibleItem) {
                    if (firstVisibleItem == 0) {
                        if (!description_view) {
                            relative_order.setVisibility(View.VISIBLE);
                            description_view = true;
                            resetBoolean();
                        }

                    }
                    Log.i("SCROLLING UP", "TRUE");
                }
                mLastFirstVisibleItem = firstVisibleItem;

            }
        });



        /*main.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                int position = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition();

                Toast.makeText(SingleResturanActivity.this, "we are in place " + positions.get(Integer.parseInt(hash.get(position))) + " hash = " + hash.get(position), Toast.LENGTH_SHORT).show();

                for (int i = 0; i < sideModels.size(); i++) {
                    ImageViewCompat.setImageTintList(Config.img[i], ColorStateList.valueOf(getResources().getColor(R.color.gray_res)));
                }
                ImageViewCompat.setImageTintList(Config.img[Integer.parseInt(hash.get(position))], ColorStateList.valueOf(getResources().getColor(R.color.yellow)));


                super.onScrollStateChanged(recyclerView, newState);
            }
        });*/


    }


    public void resetBoolean() {
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                description_view = false;
            }
        }, 2000);
    }

    public static void setNumberPickerTextColor(NumberPicker numberPicker, int color) {

        try {
            Field selectorWheelPaintField = numberPicker.getClass()
                    .getDeclaredField("mSelectorWheelPaint");
            selectorWheelPaintField.setAccessible(true);
            ((Paint) selectorWheelPaintField.get(numberPicker)).setColor(color);
        } catch (NoSuchFieldException e) {

        } catch (IllegalAccessException e) {

        } catch (IllegalArgumentException e) {
        }

        final int count = numberPicker.getChildCount();
        for (int i = 0; i < count; i++) {
            View child = numberPicker.getChildAt(i);
            if (child instanceof EditText)
                ((EditText) child).setTextColor(color);
        }
        numberPicker.invalidate();
    }

    public void informationAnimation(View v) {
        if (flag_comments || flag_tables) {
            comments.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            comments.setTextColor(Color.parseColor("#80000000"));
            tables.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            tables.setTextColor(Color.parseColor("#80000000"));
            flag_tables = false;
            flag_comments = false;
        }

        if (!flag_info) {
            ObjectAnimator animator = ColorAnimator.ofBackgroundColor(v, getResources().getColor(R.color.btn_gray), getResources().getColor(R.color.btn_cyan));
            animator.setDuration(animation_time);
            animator.start();
            animator.addListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {

                }

                @Override
                public void onAnimationEnd(Animator animation) {
                    information.setBackgroundResource(R.drawable.circle_btn_reserve);
                    information.setTextColor(getResources().getColor(android.R.color.white));
                }

                @Override
                public void onAnimationCancel(Animator animation) {

                }

                @Override
                public void onAnimationRepeat(Animator animation) {

                }
            });
        }
        flag_info = true;

    }

    public void tablesAnimation(View v) {
        if (flag_comments || flag_info) {
            comments.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            comments.setTextColor(Color.parseColor("#80000000"));
            information.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            information.setTextColor(Color.parseColor("#80000000"));
            flag_info = false;
            flag_comments = false;
        }

        if (!flag_tables) {
            ObjectAnimator animator = ColorAnimator.ofBackgroundColor(v, getResources().getColor(R.color.btn_gray), getResources().getColor(R.color.btn_cyan));
            animator.setDuration(animation_time);
            animator.start();
            animator.addListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {

                }

                @Override
                public void onAnimationEnd(Animator animation) {
                    tables.setBackgroundResource(R.drawable.circle_btn_reserve);
                    tables.setTextColor(getResources().getColor(android.R.color.white));
                }

                @Override
                public void onAnimationCancel(Animator animation) {

                }

                @Override
                public void onAnimationRepeat(Animator animation) {

                }
            });
        }
        flag_tables = true;

    }

    public void commentsAnimation(View v) {
        if (flag_tables || flag_info) {
            tables.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            tables.setTextColor(Color.parseColor("#80000000"));
            information.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            information.setTextColor(Color.parseColor("#80000000"));
            flag_info = false;
            flag_tables = false;
        }

        if (!flag_comments) {
            ObjectAnimator animator = ColorAnimator.ofBackgroundColor(v, getResources().getColor(R.color.btn_gray), getResources().getColor(R.color.btn_cyan));
            animator.setDuration(animation_time);
            animator.start();
            animator.addListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {

                }

                @Override
                public void onAnimationEnd(Animator animation) {
                    comments.setBackgroundResource(R.drawable.circle_btn_reserve);
                    comments.setTextColor(getResources().getColor(android.R.color.white));
                }

                @Override
                public void onAnimationCancel(Animator animation) {

                }

                @Override
                public void onAnimationRepeat(Animator animation) {

                }
            });
        }
        flag_comments = true;

    }

    public void informationAnimation2(View v) {
        if (flag_comments2 || flag_tables2) {
            comments2.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            comments2.setTextColor(Color.parseColor("#80000000"));
            tables2.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            tables2.setTextColor(Color.parseColor("#80000000"));
            flag_tables2 = false;
            flag_comments2 = false;
        }

        if (!flag_info2) {
            ObjectAnimator animator = ColorAnimator.ofBackgroundColor(v, getResources().getColor(R.color.btn_gray), getResources().getColor(R.color.btn_cyan));
            animator.setDuration(animation_time);
            animator.start();
            animator.addListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {

                }

                @Override
                public void onAnimationEnd(Animator animation) {
                    information2.setBackgroundResource(R.drawable.circle_btn_reserve);
                    information2.setTextColor(getResources().getColor(android.R.color.white));
                }

                @Override
                public void onAnimationCancel(Animator animation) {

                }

                @Override
                public void onAnimationRepeat(Animator animation) {

                }
            });
        }
        flag_info2 = true;

    }

    public void tablesAnimation2(View v) {
        if (flag_comments2 || flag_info2) {
            comments2.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            comments2.setTextColor(Color.parseColor("#80000000"));
            information2.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            information2.setTextColor(Color.parseColor("#80000000"));
            flag_info2 = false;
            flag_comments2 = false;
        }

        if (!flag_tables2) {
            ObjectAnimator animator = ColorAnimator.ofBackgroundColor(v, getResources().getColor(R.color.btn_gray), getResources().getColor(R.color.btn_cyan));
            animator.setDuration(animation_time);
            animator.start();
            animator.addListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {

                }

                @Override
                public void onAnimationEnd(Animator animation) {
                    tables2.setBackgroundResource(R.drawable.circle_btn_reserve);
                    tables2.setTextColor(getResources().getColor(android.R.color.white));
                }

                @Override
                public void onAnimationCancel(Animator animation) {

                }

                @Override
                public void onAnimationRepeat(Animator animation) {

                }
            });
        }
        flag_tables2 = true;

    }

    public void commentsAnimation2(View v) {
        if (flag_tables2 || flag_info2) {
            tables2.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            tables2.setTextColor(Color.parseColor("#80000000"));
            information2.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            information2.setTextColor(Color.parseColor("#80000000"));
            flag_info2 = false;
            flag_tables2 = false;
        }

        if (!flag_comments2) {
            ObjectAnimator animator = ColorAnimator.ofBackgroundColor(v, getResources().getColor(R.color.btn_gray), getResources().getColor(R.color.btn_cyan));
            animator.setDuration(animation_time);
            animator.start();
            animator.addListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {

                }

                @Override
                public void onAnimationEnd(Animator animation) {
                    comments2.setBackgroundResource(R.drawable.circle_btn_reserve);
                    comments2.setTextColor(getResources().getColor(android.R.color.white));
                }

                @Override
                public void onAnimationCancel(Animator animation) {

                }

                @Override
                public void onAnimationRepeat(Animator animation) {

                }
            });
        }
        flag_comments2 = true;

    }

    public void prepareCalendar() {
        calendar = persian_calendar.getCalendar();
        PersianDate today = calendar.getToday();

        String nameOfMonth = PersianCalendarHandler.getInstance(SingleResturanActivity.this).getMonthName(today);
        String year = calendar.formatNumber(today.getYear());

        dayofyear.setText(nameOfMonth + " " + year);


        next.setOnClickListener(v -> persian_calendar.goToNextMonth());
        prev.setOnClickListener(v -> persian_calendar.goToPreviousMonth());


        persian_calendar.setOnMonthChangedListener(date -> {
            String nameOfMonth1 = PersianCalendarHandler.getInstance(SingleResturanActivity.this).getMonthName(date);
            String year1 = calendar.formatNumber(date.getYear());

            dayofyear.setText(nameOfMonth1 + " " + year1);
        });
    }

    public void timeDeIncrease() {
        decrease.setOnClickListener(v -> {
            v.startAnimation(anim);
            if (selected_user.equals("1")) {
                Toasty.warning(SingleResturanActivity.this, "تعداد نفرات نمی تواند کمتر از یک نفر باشد.", Toasty.LENGTH_SHORT).show();
                return;
            }
            selected_user = String.valueOf(Integer.parseInt(selected_user) - 1);
            reservation_count.setText(selected_user + " نفر ");
        });

        increase.setOnClickListener(v -> {
            v.startAnimation(anim);
            selected_user = String.valueOf(Integer.parseInt(selected_user) + 1);
            reservation_count.setText(selected_user + " نفر ");
        });
    }

    public void prepareNumeric() {
        NumberPicker np = findViewById(R.id.number);
        np.setMinValue(1);
        np.setMaxValue(100);

        setNumberPickerTextColor(np, Color.parseColor("#292f54"));
        np.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() {
            @Override
            public void onValueChange(NumberPicker picker, int oldVal, int newVal) {
            }
        });
    }

    public void prepareRecyclerView() {

    }

    public void prepareOpinionRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.opinion_RecyclerView);
        List<OpinionModel> opinionModels = new ArrayList<>();
        /*temp data*/
        opinionModels.add(new OpinionModel("مسعود", "3.5", "15 دقیقه پیش", "سفارش شما در حال پیگیری است به مامور ارسال بزودی ارسال میشود."));
        opinionModels.add(new OpinionModel("مسعود", "3.5", "15 دقیقه پیش", "سفارش شما در حال پیگیری است به مامور ارسال بزودی ارسال میشود."));
        opinionModels.add(new OpinionModel("مسعود", "3.5", "15 دقیقه پیش", "سفارش شما در حال پیگیری است به مامور ارسال بزودی ارسال میشود."));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        OpinionRecyclerViewAdapter adapter = new OpinionRecyclerViewAdapter(this, opinionModels);
        adapter.setClickListener(new OpinionRecyclerViewAdapter.ItemClickListener() {
            @Override
            public void onItemClick(View view, int position) {

            }
        });
        recyclerView.setAdapter(adapter);
    }

    public void expand() {
        if (!is_collapsed) {
            CoordinatorLayout.LayoutParams params = (CoordinatorLayout.LayoutParams) collapsing_toolbar_appbarlayout.getLayoutParams();
            final AppBarLayout.Behavior behavior = (AppBarLayout.Behavior) params.getBehavior();
            offset = behavior.getTopAndBottomOffset();
            if (behavior != null) {
                ValueAnimator valueAnimator = ValueAnimator.ofInt();
                valueAnimator.setInterpolator(new DecelerateInterpolator());
                valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public void onAnimationUpdate(ValueAnimator animation) {
                        behavior.setTopAndBottomOffset((Integer) animation.getAnimatedValue());
                        collapsing_toolbar_appbarlayout.requestLayout();
                    }
                });
                valueAnimator.setIntValues(0, -2500);
                valueAnimator.setDuration(500);
                valueAnimator.start();
            }
        }
    }

    public void setFont(final Context context, final View v) {
        try {
            if (v instanceof ViewGroup) {
                ViewGroup vg = (ViewGroup) v;
                for (int i = 0; i < vg.getChildCount(); i++) {
                    View child = vg.getChildAt(i);
                    setFont(context, child);
                }
            } else if (v instanceof TextView) {
                ((TextView) v).setTypeface(Typeface.createFromAsset(context.getAssets(), "font/Bold.ttf"));
                v.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
                ((TextView) v).setGravity(View.TEXT_ALIGNMENT_CENTER);

            }
        } catch (Exception e) {
        }

    }

    private void GetRestaurantFood(String store_id) {

//        spLoader();
        new didoResturantFoodList(SingleResturanActivity.this).get_services_list(new IApiResult<List<getStoreServicesList>>() {
            @Override
            public void onResponse(Call<List<getStoreServicesList>> call, Response<List<getStoreServicesList>> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    List<getStoreServicesList> getStoreServicesLists = response.body();

                    for (int i = 0; i < getStoreServicesLists.size(); i++) {
                        getStoreServicesList getStoreServicesList = getStoreServicesLists.get(i);
                    }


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
        }, store_id);
    }

    private void getStoreDetails(String store_id) {

        new didofoodStore(this).get_store_detail(store_id, new IApiResult<GetStoreDetail>() {
            @Override
            public void onResponse(Call<GetStoreDetail> call, Response<GetStoreDetail> response, boolean Successfull) {
                if (Successfull) {

                    GetStoreDetail body = response.body();


                    ratingBar.setRating(Float.parseFloat(body.getRate()));
                    res_rate.setText(body.getRate());
                    res_title.setText(body.getTitle());
                    Glide.with(SingleResturanActivity.this).asBitmap().load(body.getLogoUrl()).into(res_img);
                    res_content.setText(body.getAddress());
                    price_to_send.setText("nothing came from server :D");


                    List<WorkingHour> workingHours = body.getWorkingHours();

                    for (int i = 0; i < workingHours.size(); i++) {
                        reserveModels.add(new ReserveModel(workingHours.get(i).getDisplayDayOfWeek(), workingHours.get(i).getDisplayOpenTime()+" - " + workingHours.get(i).getDisplayCloseTime()));
                    }
                    RecyclerView recyclerView = findViewById(R.id.month_recycler);

                    /*temp data*/
                    recyclerView.setLayoutManager(new LinearLayoutManager(SingleResturanActivity.this));
                    ReserveRecyclerViewAdapter adapter = new ReserveRecyclerViewAdapter(SingleResturanActivity.this, reserveModels);
                    adapter.setClickListener((view, position) -> {

                    });
                    recyclerView.setAdapter(adapter);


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


}
