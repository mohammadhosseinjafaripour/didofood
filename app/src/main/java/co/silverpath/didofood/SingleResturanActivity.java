package co.silverpath.didofood;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import pl.rjuszczyk.panorama.viewer.PanoramaGLSurfaceView;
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

    private MDVRLibrary mVRLibrary;
    MediaPlayerWrapper mMediaPlayerWrapper = new MediaPlayerWrapper();

    CardView card_on_scroll;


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
            switch (menuItem.getItemId()) {
                case R.id.reserve:
                    Toast.makeText(SingleResturanActivity.this, "reseve", Toast.LENGTH_SHORT).show();
                    order.setVisibility(View.GONE);
                    reserve.setVisibility(View.VISIBLE);
                    reserve_line.setVisibility(View.VISIBLE);
                    order_line.setVisibility(View.INVISIBLE);
                    break;
                case R.id.order:
                    Toast.makeText(SingleResturanActivity.this, "order", Toast.LENGTH_SHORT).show();
                    order.setVisibility(View.VISIBLE);
                    reserve.setVisibility(View.GONE);
                    reserve_line.setVisibility(View.INVISIBLE);
                    order_line.setVisibility(View.VISIBLE);

                    break;
            }
            return true;
        });
    }

    public void init() {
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
                    card_on_scroll.setCardBackgroundColor(getResources().getColor(R.color.white));
                } else if (state == EXPANDED) {
                    back.setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_IN);
                    threedot.setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_IN);
                    like.setColorFilter(getResources().getColor(android.R.color.white), PorterDuff.Mode.SRC_IN);
                    card_on_scroll.setCardBackgroundColor(getResources().getColor(R.color.transparent));

                }


            }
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

        card_on_scroll = findViewById(R.id.card_on_scroll);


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

}
