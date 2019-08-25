
package co.silverpath.didofood.amir.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import co.silverpath.didofood.R;
import java.util.List;


public class AdapterListRestaurantNotificationList extends RecyclerView.Adapter<AdapterListRestaurantNotificationList.ViewHolder> {

    private final List<String> items;

    public AdapterListRestaurantNotificationList(final List<String> items) {
        this.items = items;
    }

    @Override
    public ViewHolder onCreateViewHolder(final ViewGroup parent, final int viewType) {
        final Context context = parent.getContext();
        final View view = LayoutInflater.from(context).inflate(R.layout.item_main_list_notification, parent, false);
        final ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, final int position) {
        final String itemText = items.get(position);
        holder.title.setText(itemText);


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

    public List<String> getItems() {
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
