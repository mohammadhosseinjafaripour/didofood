
package co.silverpath.didofood.amir.adapter;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

import androidx.recyclerview.widget.RecyclerView;
import co.silverpath.didofood.Activity.AddressList;
import co.silverpath.didofood.R;
import co.silverpath.didofood.api.models.result.GetCustomerAddressesResult;


public class AdapterListAddress extends RecyclerView.Adapter<AdapterListAddress.ViewHolder> {
    List<GetCustomerAddressesResult> mData;
    private LayoutInflater mInflater;
    private ItemClickListener mClickListener;
    private Context context;

    // data is passed into the constructor
    public AdapterListAddress(Context context, List<GetCustomerAddressesResult> data) {
        this.mInflater = LayoutInflater.from(context);
        this.mData = data;
        this.context = context;
    }

    private void removeItem(int position)
    {
        mData.remove(position);
        notifyDataSetChanged();
    }

    // inflates the row layout from xml when needed
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.recyclerview_row, parent, false);
        return new ViewHolder(view);
    }

    // binds the data to the TextView in each row
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        String animal = mData.get(position).getAddress();
        holder.myTextView.setText(animal);


        holder.deleteAdress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                confirmdeleteAddress(mData.get(position).getId(),position);
            }
        });


        holder.editAddress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((AddressList)context).showDialogEdit(mData.get(position));
            }
        });
    }

    // total number of rows
    @Override
    public int getItemCount() {
        return mData.size();
    }

    public void confirmdeleteAddress(Integer idAdress,Integer posion){

        Dialog dialog_CheckMedal = new Dialog(context, R.style.dialogFadeStyle);
        dialog_CheckMedal.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog_CheckMedal.setContentView(R.layout.dialog_confirm_delete);
        dialog_CheckMedal.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        dialog_CheckMedal.setCanceledOnTouchOutside(false);
        dialog_CheckMedal.setCancelable(false);

        TextView btn_cancel=dialog_CheckMedal.findViewById(R.id.exit);
        TextView btn_accept=dialog_CheckMedal.findViewById(R.id.cancle);


        btn_cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                removeItem(posion);
                ((AddressList)context).deleteAddress(idAdress);
                dialog_CheckMedal.dismiss();

            }
        });

        btn_accept.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog_CheckMedal.dismiss();


            }
        });

        dialog_CheckMedal.show();

        dialog_CheckMedal.setOnKeyListener(new Dialog.OnKeyListener() {

            @Override
            public boolean onKey(DialogInterface arg0, int keyCode,
                                 KeyEvent event) {
                if (keyCode == KeyEvent.KEYCODE_BACK) {
                    dialog_CheckMedal.dismiss();
                }
                return true;
            }
        });
    }



    // stores and recycles views as they are scrolled off screen
    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView myTextView;
        TextView deleteAdress;
        TextView editAddress;

        ViewHolder(View itemView) {
            super(itemView);
            myTextView = itemView.findViewById(R.id.tvAnimalName);
            deleteAdress = itemView.findViewById(R.id.deleteAdress);
            editAddress = itemView.findViewById(R.id.editAddress);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            if (mClickListener != null) mClickListener.onItemClick(view, getAdapterPosition());
        }
    }



    // allows clicks events to be caught

    // parent activity will implement this method to respond to click events
    public interface ItemClickListener {
        void onItemClick(View view, int position);
    }
}
