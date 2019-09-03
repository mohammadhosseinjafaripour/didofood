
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


public class AdapterListAddress extends RecyclerView.Adapter<AdapterListAddress.ViewHolder> {

    private final List<String> items;

    public AdapterListAddress(final List<String> items) {
        this.items = items;
    }

    @Override
    public ViewHolder onCreateViewHolder(final ViewGroup parent, final int viewType) {
        final Context context = parent.getContext();
        final View view = LayoutInflater.from(context).inflate(R.layout.item_main_list_address, parent, false);
        final ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, final int position) {
        final String itemText = items.get(position);
        holder.address.setText(itemText);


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
        protected TextView address;
        protected TextView editButten;
        protected ImageView picOfAddress;

        public ViewHolder(final View itemView) {
            super(itemView);
            address = (TextView) itemView.findViewById(R.id.address);
            editButten = (TextView) itemView.findViewById(R.id.editButten);

        }
    }
}
