package com.example.a3d;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.widget.ImageViewCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ResturantsideRecyclerViewAdapter extends RecyclerView.Adapter<ResturantsideRecyclerViewAdapter.ViewHolder> {

    private List<sideModel> sideModels;
    private LayoutInflater mInflater;
    private ItemClickListener mClickListener;
    Context context;

    ResturantsideRecyclerViewAdapter(Context context, List<sideModel> sideModels) {
        this.mInflater = LayoutInflater.from(context);
        this.sideModels = sideModels;
        this.context = context;
        Config.img = new ImageView[sideModels.size()];
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.side_model, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        sideModel sideModel = sideModels.get(position);
        holder.icon.setImageResource(sideModel.getIcon());
        holder.setIsRecyclable(false);


        if (Config.row_index == position) {
            ImageViewCompat.setImageTintList(holder.icon, ColorStateList.valueOf(context.getResources().getColor(R.color.yellow)));
        } else {
            ImageViewCompat.setImageTintList(holder.icon, ColorStateList.valueOf(context.getResources().getColor(R.color.gray_res)));
        }

        Config.img[position] = holder.icon;


    }

    @Override
    public int getItemCount() {
        return sideModels.size();
    }


    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        ImageView icon;
        LinearLayout linear;

        ViewHolder(View itemView) {
            super(itemView);
            icon = itemView.findViewById(R.id.icon);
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
}