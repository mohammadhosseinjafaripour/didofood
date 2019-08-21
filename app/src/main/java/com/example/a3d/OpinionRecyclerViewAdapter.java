package com.example.a3d;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import org.w3c.dom.Text;

import java.util.List;

public class OpinionRecyclerViewAdapter extends RecyclerView.Adapter<OpinionRecyclerViewAdapter.ViewHolder> {

    private List<OpinionModel> opinionModels;
    private LayoutInflater mInflater;
    private ItemClickListener mClickListener;
    Context context;
    public static int count;

    OpinionRecyclerViewAdapter(Context context, List<OpinionModel> opinionModels) {
        this.mInflater = LayoutInflater.from(context);
        this.opinionModels = opinionModels;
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
        //holder.setIsRecyclable(false);

        OpinionModel opinionModel = opinionModels.get(position);

        holder.name.setText(opinionModel.getName());
        holder.time.setText(opinionModel.getTime());
        holder.rating_main.setRating(Float.parseFloat(opinionModel.getRating()));
        holder.opinion.setText(opinionModel.getOpinion());


    }

    @Override
    public int getItemCount() {
        return opinionModels.size();
    }


    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView name, time, opinion;
        RatingBar rating_main;


        ViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.name);
            time = itemView.findViewById(R.id.time);
            opinion = itemView.findViewById(R.id.opinion);
            rating_main = itemView.findViewById(R.id.rating_main);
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