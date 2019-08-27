package co.silverpath.didofood;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import es.dmoral.toasty.Toasty;

public class ShopCartMiddleRecyclerViewAdapter extends RecyclerView.Adapter<ShopCartMiddleRecyclerViewAdapter.ViewHolder> {

    private List<ShopCartMiddleModel> shopCartModels;
    private LayoutInflater mInflater;
    private ItemClickListener mClickListener;
    private Animation anim;
    private Context context;
    String[] selected_user = null;
    int global_model_size = 0;
    int item_count = -1;
    TextView final_total_price, final_total_tv;

    ShopCartMiddleRecyclerViewAdapter(Context context, List<ShopCartMiddleModel> shopCartModels) {
        this.mInflater = LayoutInflater.from(context);
        this.shopCartModels = shopCartModels;
        selected_user = new String[shopCartModels.size()];
        global_model_size = shopCartModels.size();
        this.context = context;
        item_count = shopCartModels.size();
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.shop_card_middle, parent, false);
        init();
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        ShopCartMiddleModel shopCartModel = shopCartModels.get(position);

        holder.title.setText(shopCartModel.getTitle());
        holder.count.setText(shopCartModel.getCount());

        holder.price.setText(String.format("%.0f", Float.parseFloat(shopCartModel.getCount()) * Float.parseFloat(shopCartModel.price)) + " تومان ");

        selected_user[position] = shopCartModel.getCount();

        holder.decrease.setOnClickListener(v -> {
            v.startAnimation(anim);
            if (selected_user[position].equals("1")) {
                Toasty.warning(context, "تعداد نمی تواند کمتر از یک نفر باشد.", Toasty.LENGTH_SHORT).show();
                return;
            }
            selected_user[position] = String.valueOf(Integer.parseInt(selected_user[position]) - 1);
            holder.count.setText(selected_user[position]);
            shopCartModels.remove(shopCartModel);
            shopCartModel.setCount(selected_user[position]);
            shopCartModels.add(position, shopCartModel);
            holder.price.setText(String.format("%.0f", Float.parseFloat(shopCartModel.getCount()) * Float.parseFloat(shopCartModel.price)) + " تومان ");
            calculatePrice();
        });

        holder.increase.setOnClickListener(v -> {
            v.startAnimation(anim);
            selected_user[position] = String.valueOf(Integer.parseInt(selected_user[position]) + 1);
            holder.count.setText(selected_user[position]);
            shopCartModel.setCount(selected_user[position]);
            shopCartModels.remove(shopCartModel);
            shopCartModels.add(position, shopCartModel);
            holder.price.setText(String.format("%.0f", Float.parseFloat(shopCartModel.getCount()) * Float.parseFloat(shopCartModel.price)) + " تومان ");
            calculatePrice();
        });

        if (position == item_count - 1) {
            final_total_price = holder.total_price;
            final_total_tv = holder.total_tv;
            holder.card_total.setVisibility(View.VISIBLE);
            calculatePrice();
        }


    }

    @Override
    public int getItemCount() {
        return shopCartModels.size();
    }


    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView title, count, sub_title, price, total_price, total_tv;
        ImageView increase, decrease;
        CardView card_total;

        ViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.title);
            count = itemView.findViewById(R.id.reservation_count);
            increase = itemView.findViewById(R.id.increase);
            sub_title = itemView.findViewById(R.id.sub_title);
            price = itemView.findViewById(R.id.price);
            decrease = itemView.findViewById(R.id.decrease);
            total_tv = itemView.findViewById(R.id.total_tv);
            total_price = itemView.findViewById(R.id.total_price);
            card_total = itemView.findViewById(R.id.card_total);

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


    public void calculatePrice() {
        Float total_price = 0f;
        for (ShopCartMiddleModel shopCartMiddleModel : shopCartModels) {
            total_price += Float.parseFloat(shopCartMiddleModel.getCount()) * Float.parseFloat(shopCartMiddleModel.getPrice());
        }
        if (final_total_price != null)
            final_total_price.setText(String.format("%.0f", total_price) + " تومان ");
    }

    void setClickListener(ItemClickListener itemClickListener) {
        this.mClickListener = itemClickListener;
    }

    public interface ItemClickListener {
        void onItemClick(View view, int position);
    }
}