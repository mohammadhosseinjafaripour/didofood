package co.silverpath.didofood;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.ImageViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import co.silverpath.didofood.sideModel;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

public class SingleResturanActivity extends AppCompatActivity {

    private int draggingView = -1;
    RecyclerView side;
    ListView main;
    TextView position;
    HashMap<Integer, Integer> positions = new HashMap<>();
    HashMap<Integer, String> hash = new HashMap<>();
    List<sideModel> sideModels;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_single_resturan);
        preparesideRecyclerView();
        prepareMainRecyclerView();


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

        main.setAdapter(customAdapter);


        main.setOnScrollListener(new AbsListView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(AbsListView view, int scrollState) {
//                int position = view.getChildAt(0).getVerticalScrollbarPosition();
                int position = main.getFirstVisiblePosition() + 3;

                Toast.makeText(SingleResturanActivity.this, "we are in place " + positions.get(Integer.parseInt(hash.get(position))) + " hash = " + hash.get(position), Toast.LENGTH_SHORT).show();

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
