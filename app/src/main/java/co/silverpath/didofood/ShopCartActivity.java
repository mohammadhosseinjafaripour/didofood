package co.silverpath.didofood;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import co.silverpath.didofood.utils.ColorAnimator;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

public class ShopCartActivity extends AppCompatActivity {

    Button reserve, order;
    Boolean flag_reserve = true, flag_order = false;
    int animation_time = 200;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shop_cart);
        find();
        prepareRecyclerView();
        Listener();
    }

    public void prepareRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        List<ShopCartModel> shopCartModels = new ArrayList<>();
        /*temp data*/
        shopCartModels.add(new ShopCartModel("رستوران ملک", "۲۲ اردیبهشت ۱۳۹۸", "۲۲:۴۵", "5"));
        shopCartModels.add(new ShopCartModel("رستوران ملک", "۲۲ اردیبهشت ۱۳۹۸", "۲۲:۴۵", "5"));
        shopCartModels.add(new ShopCartModel("رستوران ملک", "۲۲ اردیبهشت ۱۳۹۸", "۲۲:۴۵", "5"));
        shopCartModels.add(new ShopCartModel("رستوران ملک", "۲۲ اردیبهشت ۱۳۹۸", "۲۲:۴۵", "5"));
        shopCartModels.add(new ShopCartModel("رستوران ملک", "۲۲ اردیبهشت ۱۳۹۸", "۲۲:۴۵", "5"));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ShopCartRecyclerViewAdapter adapter = new ShopCartRecyclerViewAdapter(this, shopCartModels);
        adapter.setClickListener((view, position) -> {

        });
        recyclerView.setAdapter(adapter);

    }

    public void prepareSecondRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        List<ShopCartMiddleModel> shopCartModels = new ArrayList<>();
        /*temp data*/
        shopCartModels.add(new ShopCartMiddleModel("رستوران ملک", "به همراه برنج و انواع سبزیجات که برای بدن مفید است", "1000", "5"));
        shopCartModels.add(new ShopCartMiddleModel("رستوران ملک", "به همراه برنج و انواع سبزیجات که برای بدن مفید است", "1000", "5"));
        shopCartModels.add(new ShopCartMiddleModel("رستوران ملک", "به همراه برنج و انواع سبزیجات که برای بدن مفید است", "1000", "5"));
        shopCartModels.add(new ShopCartMiddleModel("رستوران ملک", "به همراه برنج و انواع سبزیجات که برای بدن مفید است", "1000", "5"));
        shopCartModels.add(new ShopCartMiddleModel("رستوران ملک", "به همراه برنج و انواع سبزیجات که برای بدن مفید است", "1000", "5"));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ShopCartMiddleRecyclerViewAdapter adapter = new ShopCartMiddleRecyclerViewAdapter(this, shopCartModels);
        adapter.setClickListener((view, position) -> {

        });
        recyclerView.setAdapter(adapter);

    }


    public void find() {
        reserve = findViewById(R.id.reserve);
        order = findViewById(R.id.order);
    }

    public void Listener() {
        order.setOnClickListener(v -> {
            orderAnimation(v);
            if (flag_order) {
                Toast.makeText(ShopCartActivity.this, "order", Toast.LENGTH_SHORT).show();
                prepareSecondRecyclerView();
            }
        });

        reserve.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                reserveAnimation(v);
                if (flag_reserve) {
                    Toast.makeText(ShopCartActivity.this, "reserve", Toast.LENGTH_SHORT).show();
                    prepareRecyclerView();
                }
            }
        });
    }

    public void reserveAnimation(View v) {
        if (flag_order) {
            order.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            order.setTextColor(Color.parseColor("#80000000"));
            flag_order = false;
        }

        if (!flag_reserve) {
            ObjectAnimator animator = ColorAnimator.ofBackgroundColor(v, getResources().getColor(R.color.btn_gray), getResources().getColor(R.color.btn_cyan));
            animator.setDuration(animation_time);
            animator.start();
            animator.addListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {

                }

                @Override
                public void onAnimationEnd(Animator animation) {
                    reserve.setBackgroundResource(R.drawable.circle_btn_reserve);
                    reserve.setTextColor(getResources().getColor(android.R.color.white));
                }

                @Override
                public void onAnimationCancel(Animator animation) {

                }

                @Override
                public void onAnimationRepeat(Animator animation) {

                }
            });
        }
        flag_reserve = true;

    }

    public void orderAnimation(View v) {
        if (flag_reserve) {
            reserve.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            reserve.setTextColor(Color.parseColor("#80000000"));
            flag_reserve = false;
        }

        if (!flag_order) {
            ObjectAnimator animator = ColorAnimator.ofBackgroundColor(v, getResources().getColor(R.color.btn_gray), getResources().getColor(R.color.btn_cyan));
            animator.setDuration(animation_time);
            animator.start();
            animator.addListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {

                }

                @Override
                public void onAnimationEnd(Animator animation) {
                    order.setBackgroundResource(R.drawable.circle_btn_reserve);
                    order.setTextColor(getResources().getColor(android.R.color.white));
                }

                @Override
                public void onAnimationCancel(Animator animation) {

                }

                @Override
                public void onAnimationRepeat(Animator animation) {

                }
            });
        }
        flag_order = true;

    }

}
