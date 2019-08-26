
package co.silverpath.didofood.amir.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;



import java.util.List;

import androidx.recyclerview.widget.RecyclerView;
import co.silverpath.didofood.R;
import co.silverpath.didofood.api.models.result.FavoriteStoresResult;


public class AdapterListRestaurantMontakhab extends RecyclerView.Adapter<AdapterListRestaurantMontakhab.ViewHolder> {

    private final List<FavoriteStoresResult> items;

    public AdapterListRestaurantMontakhab(final List<FavoriteStoresResult> items) {
        this.items = items;
    }

    @Override
    public ViewHolder onCreateViewHolder(final ViewGroup parent, final int viewType) {
        final Context context = parent.getContext();
        final View view = LayoutInflater.from(context).inflate(R.layout.item_main_list_resturan_montakhab, parent, false);
        final ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    public void addItem(FavoriteStoresResult favoriteStoresResult)
    {
        items.add(favoriteStoresResult);
        notifyDataSetChanged();
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, final int position) {
        FavoriteStoresResult itemText = items.get(position);
        holder.title.setText(itemText.getType() + " " +itemText.getStoreTitle());
        holder.description.setText(itemText.getAddress());


        //            if (items.get(i).getLogoImage()!=null){
//                Glide.with(context)
//                        .load(items.get(i).getLogoImage().getUrl())
//                        .apply(new RequestOptions()
//                                .placeholder(R.drawable.pelato_dark)
//                                .error(R.drawable.pelato_dark)
//                                .diskCacheStrategy(DiskCacheStrategy.ALL))
//                        .into(holder.pelato_image);
//            }else {
//                holder.picOfrestoran.setImageResource(R.drawable.pelato_dark);
//            }

    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public List<FavoriteStoresResult> getItems() {
        return items;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        protected TextView title;
        protected TextView description;
        protected TextView rateOfResturan;
        protected ImageView picOfrestoran;

        public ViewHolder(final View itemView) {
            super(itemView);
            title = (TextView) itemView.findViewById(R.id.title);
            description = (TextView) itemView.findViewById(R.id.description);
            rateOfResturan = (TextView) itemView.findViewById(R.id.rateOfResturan);

        }
    }
}
