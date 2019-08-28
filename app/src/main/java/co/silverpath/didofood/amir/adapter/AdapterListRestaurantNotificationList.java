
package co.silverpath.didofood.amir.adapter;

import android.content.Context;
import android.graphics.Color;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import co.silverpath.didofood.R;
import co.silverpath.didofood.api.models.result.NotificationList;
import co.silverpath.didofood.api.models.result.NotificationList_;

import java.util.List;


public class AdapterListRestaurantNotificationList extends RecyclerView.Adapter<AdapterListRestaurantNotificationList.ViewHolder> {

    private final List<NotificationList_> items;
    private final Context context;

    public AdapterListRestaurantNotificationList(final List<NotificationList_> items, Context context) {
        this.items = items;
        this.context = context;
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
        NotificationList_ notificationList = items.get(position);
        holder.title.setText(notificationList.getTitle());
        holder.body.setText(notificationList.getBody());
        holder.date.setText(notificationList.getDate());

        switch (notificationList.getStatus()) {
            case 1:
                holder.title.setTextColor(Color.parseColor("#8fcb51"));
                holder.status.setVisibility(View.VISIBLE);
                //Glide.with(context).asBitmap().load(R.drawable.ic_bell).into(holder.status);
                break;
            case 2:
                holder.title.setTextColor(Color.parseColor("#000000"));
                break;
            case 3:
                holder.title.setTextColor(Color.YELLOW);
                break;
            case 4:
                holder.title.setTextColor(Color.parseColor("#e87272"));
                break;
        }


    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public List<NotificationList_> getItems() {
        return items;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, body, date;
        ImageView status;

        public ViewHolder(final View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.title);
            body = itemView.findViewById(R.id.body);
            status = itemView.findViewById(R.id.status);
            date = itemView.findViewById(R.id.date);

        }
    }
}
