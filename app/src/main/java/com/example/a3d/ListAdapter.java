package com.example.a3d;

import android.content.ClipData;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;

import com.bumptech.glide.Glide;

import java.util.List;

public class ListAdapter extends ArrayAdapter<RestaurantMainModel> {

    private int resourceLayout;
    private Context mContext;

    public ListAdapter(Context context, int resource, List<RestaurantMainModel> items) {
        super(context, resource, items);
        this.resourceLayout = resource;
        this.mContext = context;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        LinearLayout category;
        TextView main_title, title, sub_title, price;
        ImageView icon;
        CardView cube;
        RelativeLayout plus;
        LinearLayout lin_restaurant;

        View itemView = convertView;

        if (itemView == null) {
            LayoutInflater vi;
            vi = LayoutInflater.from(mContext);
            itemView = vi.inflate(resourceLayout, null);
        }

        RestaurantMainModel restaurantMainModel = getItem(position);

        if (restaurantMainModel != null) {
            category = itemView.findViewById(R.id.cat);
            main_title = itemView.findViewById(R.id.main_title);
            icon = itemView.findViewById(R.id.icon_r);
            title = itemView.findViewById(R.id.title);
            sub_title = itemView.findViewById(R.id.sub_title);
            plus = itemView.findViewById(R.id.plus);
            cube = itemView.findViewById(R.id.cube);
            price = itemView.findViewById(R.id.price);
            lin_restaurant = itemView.findViewById(R.id.lin_restaurant);


            if (restaurantMainModel.getMain_icon().length() == 0) {
                category.setVisibility(View.GONE);
            } else {
                category.setVisibility(View.VISIBLE);
                if (restaurantMainModel.getMain_title().length() != 0) {
                    main_title.setText(restaurantMainModel.main_title);
                }
                if (restaurantMainModel.getMain_icon().length() != 0) {
                    Glide.with(mContext).asBitmap().load(restaurantMainModel.getMain_icon()).into(icon);
                }


            }


            title.setText(restaurantMainModel.getTitle());
            price.setText(restaurantMainModel.getPrice());
            sub_title.setText(restaurantMainModel.getSub_title());


        }

        return itemView;
    }

}