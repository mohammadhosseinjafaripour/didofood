package com.example.a3d;

import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.squareup.picasso.Picasso;

import java.util.List;

public class RestaurantMainRecyclerViewAdapter extends RecyclerView.Adapter<RestaurantMainRecyclerViewAdapter.ViewHolder> {

    private List<RestaurantMainModel> restaurantMainModels;
    private LayoutInflater mInflater;
    private ItemClickListener mClickListener;
    Context context;
    public static int count;
    RestaurantMainModel restaurantMainModel;

    RestaurantMainRecyclerViewAdapter(Context context, List<RestaurantMainModel> restaurantMainModels) {
        this.mInflater = LayoutInflater.from(context);
        this.restaurantMainModels = restaurantMainModels;
        this.context = context;
        count = getItemCount();
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.resturant_model, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        // holder.setIsRecyclable(false);

        restaurantMainModel = restaurantMainModels.get(position);
        if (restaurantMainModel.getMain_icon().length() == 0) {
            holder.category.setVisibility(View.GONE);
        } else {
            holder.category.setVisibility(View.VISIBLE);
            if (restaurantMainModel.getMain_title().length() != 0) {
                holder.main_title.setText(restaurantMainModel.main_title);
            }
            if (restaurantMainModel.getMain_icon().length() != 0) {
                Glide.with(context).asBitmap().load(restaurantMainModel.getMain_icon()).into(holder.icon);
            }


        }


        holder.title.setText(restaurantMainModel.getTitle());
        holder.price.setText(restaurantMainModel.getPrice());
        holder.sub_title.setText(restaurantMainModel.getSub_title());




       /* if (position == (count - 1)) {
            setMarginBottom(holder.lin_restaurant, 300);
        }*/

    }

    @Override
    public int getItemCount() {
        return restaurantMainModels.size();
    }


    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        LinearLayout category;
        TextView main_title, title, sub_title, price;
        ImageView icon;
        CardView cube;
        RelativeLayout plus;
        LinearLayout lin_restaurant;


        ViewHolder(View itemView) {
            super(itemView);
            category = itemView.findViewById(R.id.cat);
            main_title = itemView.findViewById(R.id.main_title);
            icon = itemView.findViewById(R.id.icon_r);
            title = itemView.findViewById(R.id.title);
            sub_title = itemView.findViewById(R.id.sub_title);
            plus = itemView.findViewById(R.id.plus);
            cube = itemView.findViewById(R.id.cube);
            price = itemView.findViewById(R.id.price);
            lin_restaurant = itemView.findViewById(R.id.lin_restaurant);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            if (mClickListener != null) mClickListener.onItemClick(view, getAdapterPosition());
        }
    }


    void setClickListener(ItemClickListener itemClickListener) {
        this.mClickListener = itemClickListener;
    }

    public interface ItemClickListener {
        void onItemClick(View view, int position);
    }

    public static void setMarginBottom(View v, int bottom) {
        ViewGroup.MarginLayoutParams params =
                (ViewGroup.MarginLayoutParams) v.getLayoutParams();
        params.setMargins(params.leftMargin, params.topMargin,
                params.rightMargin, bottom);
    }
}