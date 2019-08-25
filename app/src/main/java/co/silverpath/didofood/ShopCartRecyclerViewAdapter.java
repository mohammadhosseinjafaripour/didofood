package co.silverpath.didofood;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import es.dmoral.toasty.Toasty;

public class ShopCartRecyclerViewAdapter extends RecyclerView.Adapter<ShopCartRecyclerViewAdapter.ViewHolder> {

    private List<ShopCartModel> shopCartModels;
    private LayoutInflater mInflater;
    private ItemClickListener mClickListener;
    private Animation anim;
    private Context context;
    String[] selected_user = null;
    int global_model_size = 0;

    ShopCartRecyclerViewAdapter(Context context, List<ShopCartModel> shopCartModels) {
        this.mInflater = LayoutInflater.from(context);
        this.shopCartModels = shopCartModels;
        selected_user = new String[shopCartModels.size()];
        global_model_size = shopCartModels.size();
        this.context = context;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.shop_card, parent, false);
        init();
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        ShopCartModel shopCartModel = shopCartModels.get(position);
        holder.time.setText(shopCartModel.getTime());
        holder.date.setText(shopCartModel.getDate());
        holder.title.setText(shopCartModel.getTitle());
        holder.count.setText(shopCartModel.getCount() + " نفر ");
        selected_user[position] = shopCartModel.getCount();


        holder.decrease.setOnClickListener(v -> {
            v.startAnimation(anim);
            if (selected_user[position].equals("1")) {
                Toasty.warning(context, "تعداد نفرات نمی تواند کمتر از یک نفر باشد.", Toasty.LENGTH_SHORT).show();
                return;
            }
            selected_user[position] = String.valueOf(Integer.parseInt(selected_user[position]) - 1);
            holder.count.setText(selected_user[position] + " نفر ");
        });

        holder.increase.setOnClickListener(v -> {
            v.startAnimation(anim);
            selected_user[position] = String.valueOf(Integer.parseInt(selected_user[position]) + 1);
            holder.count.setText(selected_user[position] + " نفر ");
        });

    }

    @Override
    public int getItemCount() {
        return shopCartModels.size();
    }


    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView time, date, title, count;
        ImageView increase, decrease;
        View view;

        ViewHolder(View itemView) {
            super(itemView);
            time = itemView.findViewById(R.id.time);
            date = itemView.findViewById(R.id.date);
            title = itemView.findViewById(R.id.title);
            count = itemView.findViewById(R.id.reservation_count);
            increase = itemView.findViewById(R.id.increase);
            decrease = itemView.findViewById(R.id.decrease);
            view = itemView.findViewById(R.id.order);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            if (mClickListener != null) mClickListener.onItemClick(view, getAdapterPosition());
        }
    }

    public void init() {
        anim = AnimationUtils.loadAnimation(context, R.anim.scale);
    }


    void setClickListener(ItemClickListener itemClickListener) {
        this.mClickListener = itemClickListener;
    }

    public interface ItemClickListener {
        void onItemClick(View view, int position);
    }
}