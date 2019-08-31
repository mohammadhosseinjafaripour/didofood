package co.silverpath.didofood.amir.adapter;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;

import java.util.List;

import androidx.recyclerview.widget.RecyclerView;
import co.silverpath.didofood.R;
import co.silverpath.didofood.amir.model_fake.ProvidersKindOfFood;
import co.silverpath.didofood.amir.model_fake.ProvidersKindOfFoodMainPage;

//import silverpath.ir.splibrary.spGraphic.SpAnimationUtils;


/**
 * Created by SilverPath04 on 08/03/2018.
 */

public class Kind_foot_resturan_Adapter extends RecyclerView.Adapter<Kind_foot_resturan_Adapter.ViewHolder> {


    private List<ProvidersKindOfFood> itemsKindFood;
    private Context context;
//    SpAnimationUtils spAnimationUtils;


    public Kind_foot_resturan_Adapter(List<ProvidersKindOfFood> items, Context context) {
        this.itemsKindFood = items;
        this.context = context;
//        spAnimationUtils=new SpAnimationUtils(context);
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.row_kind_resturan,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int i) {


        try {
//            spAnimationUtils.ScaleViewSmall(holder.itemView, 500);
            holder.kind_foot_name.setText(itemsKindFood.get(i).getTitle());



//            if (itemsKindFood.get(i).getUrl()!=null){
//                Glide.with(context)
//                        .load(itemsKindFood.get(i).getUrl())
//                        .apply(new RequestOptions()
////                                .placeholder(R.drawable.pelato_dark)
////                                .error(R.drawable.pelato_dark)
//                                .diskCacheStrategy(DiskCacheStrategy.ALL))
//                        .into(holder.kind_foot_image);
//            }else {
////                holder.pelato_image.setImageResource(R.drawable.pelato_dark);
//            }
        }catch (Exception e){
            Log.i("getMessage",e.getMessage());
        }

    }

    @Override
    public int getItemCount() {
        return itemsKindFood.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView kind_foot_image;
        TextView kind_foot_name;


        public ViewHolder(View itemView) {
            super(itemView);


            kind_foot_image=itemView.findViewById(R.id.imageResturan);
            kind_foot_name=itemView.findViewById(R.id.titleResturan);



            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    itemView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

//                            int pos=getAdapterPosition();
//                            Intent intent=new Intent(context,Pelato_Page_Activity.class);
//                            intent.putExtra("id",items.get(pos).getId());
//                            context.startActivity(intent);
//                            ((MainActivity)context).overridePendingTransition(R.anim.slide_left_anim, R.anim.empty);


                        }
                    });
                }
            });


        }
    }
}
