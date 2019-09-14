package co.silverpath.didofood;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;

public class FoodFragment extends Fragment {

    String img;
    String title;
    String sub_title;
    String rate;
    String star;
    PagerModel pagerModel = null;
    ImageView img_view;
    TextView title_tv, sub_title_tv, rating_num;
    RatingBar rating;
    CardView card_food;

    public static FoodFragment newInstance(PagerModel pagerModel) {
        FoodFragment fragmentFirst = new FoodFragment();
        Bundle args = new Bundle();

        args.putString("img_url", pagerModel.img_url);
        args.putString("title", pagerModel.title);
        args.putString("sub_title", pagerModel.sub_title);
        args.putString("rate", pagerModel.rate);
        args.putString("star", pagerModel.star);
        fragmentFirst.setArguments(args);
        return fragmentFirst;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        img = getArguments().getString("img_url");
        title = getArguments().getString("title");
        sub_title = getArguments().getString("sub_title");
        rate = getArguments().getString("rate");
        star = getArguments().getString("star");
        this.pagerModel = new PagerModel(img, title, sub_title, rate, star);


    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.viewpager_card, container, false);
        find(view);
        Glide.with(this).asBitmap().load(pagerModel.img_url).into(img_view);
        title_tv.setText(pagerModel.title);
        sub_title_tv.setText(pagerModel.sub_title);
        sub_title_tv.setText(pagerModel.sub_title);
        rating.setRating(Float.parseFloat(pagerModel.star));
        rating_num.setText(pagerModel.rate);

        view.findViewById(R.id.reserve_btn).setOnClickListener(v -> {
            // TODO: 21/08/2019 sampel intent
            Intent intent = new Intent(getContext(), SingleResturanActivity.class);
            startActivity(intent);
        });

        card_food.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), SingleResturanActivity.class);
            startActivity(intent);
        });


        return view;
    }


    public void find(View view) {
        img_view = view.findViewById(R.id.img_url);
        title_tv = view.findViewById(R.id.title);
        sub_title_tv = view.findViewById(R.id.sub_title);
        rating_num = view.findViewById(R.id.rating_num);
        rating = view.findViewById(R.id.rating);
        card_food = view.findViewById(R.id.card_food);
    }
}