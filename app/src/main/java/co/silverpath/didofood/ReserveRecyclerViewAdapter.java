package co.silverpath.didofood;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ReserveRecyclerViewAdapter extends RecyclerView.Adapter<ReserveRecyclerViewAdapter.ViewHolder> {

    private List<ReserveModel> reserveModels;
    private LayoutInflater mInflater;
    private ItemClickListener mClickListener;

    ReserveRecyclerViewAdapter(Context context, List<ReserveModel> reserveModels) {
        this.mInflater = LayoutInflater.from(context);
        this.reserveModels = reserveModels;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.reserve_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        ReserveModel reserveModel = reserveModels.get(position);
        holder.time.setText(reserveModel.getTime());
        holder.dayofweek.setText(reserveModel.getDayofweek());
    }

    @Override
    public int getItemCount() {
        return reserveModels.size();
    }


    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView time, dayofweek;

        ViewHolder(View itemView) {
            super(itemView);
            time = itemView.findViewById(R.id.time);
            dayofweek = itemView.findViewById(R.id.dayofweek);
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