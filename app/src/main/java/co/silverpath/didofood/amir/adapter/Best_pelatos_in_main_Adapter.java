package co.silverpath.didofood.amir.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;

import androidx.recyclerview.widget.RecyclerView;

import co.silverpath.didofood.R;
import java.util.List;

import co.silverpath.didofood.amir.model_fake.Providers;
import co.silverpath.didofood.api.models.result.GetStoreListResult;
import co.silverpath.didofood.api.models.result.Store;
import co.silverpath.didofood.api.services.IApiResult;


/**
 * Created by SilverPath04 on 08/03/2018.
 */

public class Best_pelatos_in_main_Adapter extends RecyclerView.Adapter<Best_pelatos_in_main_Adapter.ViewHolder> {

    private List<Store> items;
    private Context context;




    public Best_pelatos_in_main_Adapter(List<Store> items, Context context) {
        this.items = items;
        this.context = context;

    }



    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_item_resturan, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int i) {




        try {
//            spAnimationUtils.ScaleViewSmall(holder.itemView, 500);
            holder.title.setText(items.get(i).getTitle());
            holder.sub_title.setText(items.get(i).getTypeDescription());
            holder.rating.setText(items.get(i).getRate().toString());

            holder.ratingBar.setRating(items.get(i).getRate().floatValue());

            if (items.get(i).getLogoUrl()!=null){
                Glide.with(context)
                        .load(items.get(i).getLogoUrl())
                        .apply(new RequestOptions()
//                                .placeholder(R.drawable.pelato_dark)
//                                .error(R.drawable.pelato_dark)
                                .diskCacheStrategy(DiskCacheStrategy.ALL))
                        .into(holder.img_url);
            }else {
//                holder.pelato_image.setImageResource(R.drawable.pelato_dark);
            }

        } catch (Exception e) {
        }


    }

    @Override
    public int getItemCount() {
        return items.size();
    }


    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView rating;
        ImageView img_url;
        TextView title,sub_title,discount;
        RatingBar ratingBar;


        public ViewHolder(View itemView) {
            super(itemView);

            rating=itemView.findViewById(R.id.rating_num);
            img_url=itemView.findViewById(R.id.img_url);
            title=itemView.findViewById(R.id.title);
            sub_title=itemView.findViewById(R.id.sub_title);
            discount=itemView.findViewById(R.id.discount);
            ratingBar=itemView.findViewById(R.id.rating);


            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    try {
                        int pos = getAdapterPosition();

                        if (items.get(pos).getId() != null && !items.get(pos).getId().equals("")) {
//                            Intent intent = new Intent(context, Pelato_Page_Activity.class);
//                            intent.putExtra("id", items.get(pos).getId());
//                            context.startActivity(intent);
//                            ((MainActivity) context).overridePendingTransition(R.anim.slide_left_anim, R.anim.empty);
                        }

                    } catch (Exception e) {
                    }
                }
            });


        }
    }


}
