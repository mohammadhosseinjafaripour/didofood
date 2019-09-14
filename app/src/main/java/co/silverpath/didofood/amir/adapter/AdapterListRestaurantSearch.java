
package co.silverpath.didofood.amir.adapter;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;

import java.util.List;

import androidx.recyclerview.widget.RecyclerView;
import co.silverpath.didofood.R;
import co.silverpath.didofood.api.models.request.AddFavoriteStoreRequest;
import co.silverpath.didofood.api.models.request.RemoveFavoriteStoreRequest;
import co.silverpath.didofood.api.models.result.Store;
import co.silverpath.didofood.api.models.result.StoreList;
import co.silverpath.didofood.api.services.IApiResult;
import co.silverpath.didofood.api.services.didofoodCustomersService;
import retrofit2.Call;
import retrofit2.Response;


public class AdapterListRestaurantSearch extends RecyclerView.Adapter<AdapterListRestaurantSearch.ViewHolder> {

    private final List<Store> items;
     Context context;
    public AdapterListRestaurantSearch(final List<Store> items) {
        this.items = items;
    }


    private void removeItem(int position)
    {
        items.remove(position);
        notifyDataSetChanged();
    }

    @Override
    public ViewHolder onCreateViewHolder(final ViewGroup parent, final int viewType) {
        context = parent.getContext();
        final View view = LayoutInflater.from(context).inflate(R.layout.item_main_list_resturan_montakhab, parent, false);
        final ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    public void addItem(Store favoriteStoresResult)
    {
        items.add(favoriteStoresResult);
        notifyDataSetChanged();
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, final int position) {
//        StoreList itemText = items.get(position);
//        holder.title.setText(itemText.getType() + " " +itemText.getStoreTitle());
//        holder.description.setText(itemText.getAddress());
//
//
//        holder.rateOfResturan.setText(items.get(position).getRating().toString());
//
//        holder.rating.setRating(items.get(position).getRating().floatValue());

        if (items.get(position).getLogoUrl()!=null){
            Glide.with(context)
                    .load(items.get(position).getLogoUrl())
                    .apply(new RequestOptions()
//                                .placeholder(R.drawable.pelato_dark)
//                                .error(R.drawable.pelato_dark)
                            .diskCacheStrategy(DiskCacheStrategy.ALL))
                    .into(holder.image);
        }else {
//                holder.pelato_image.setImageResource(R.drawable.pelato_dark);
        }




        holder.favorateButten.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                state_favorite_store(items.get(position).getId().toString(),position);

            }
        });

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

    public List<Store> getItems() {
        return items;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        protected TextView title;
        protected TextView description;
        protected TextView rateOfResturan;
        protected ImageView picOfrestoran;
        protected ImageView favorateButten;
        protected ImageView image;
        protected RatingBar rating;

        public ViewHolder(final View itemView) {
            super(itemView);
            title = (TextView) itemView.findViewById(R.id.title);
            description = (TextView) itemView.findViewById(R.id.description);
            rateOfResturan = (TextView) itemView.findViewById(R.id.rateOfResturan);
            favorateButten =  itemView.findViewById(R.id.favorateButten);
            image =  itemView.findViewById(R.id.image);
            rating =  itemView.findViewById(R.id.rating);
            favorateButten =  itemView.findViewById(R.id.favorateButten);






        }
    }



    //متدی اضافه گردن به لیست علاقه مندی ها
    private void add_favorite_store(String store_id) {
//        spLoader();
        AddFavoriteStoreRequest addFavoriteStoreRequest = new AddFavoriteStoreRequest();
        addFavoriteStoreRequest.setStoreId(store_id);
        new didofoodCustomersService(context).add_favorite_store(addFavoriteStoreRequest, new IApiResult<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    String getDocsCategoriesList = response.body();


                } else {
                    Log.i("getDocsCategoriesList", "no1");
//                    spLoader.dismiss();
                }

            }

            @Override
            public void onFailure() {
//                spLoader.dismiss();
                Log.i("getDocsCategoriesList", "no2");
            }

            @Override
            public void unableToConnection() {
//                spLoader.dismiss();
                Log.i("getDocsCategoriesList", "no3");
            }
        });
    }


    //متدی حذف کردن از لیست علاقه مندی ها
    private void remove_favorite_store(String store_id,int position) {
//        spLoader();
        RemoveFavoriteStoreRequest removeFavoriteStoreRequest = new RemoveFavoriteStoreRequest();
        removeFavoriteStoreRequest.setStoreId(store_id);
        new didofoodCustomersService(context).remove_favorite_store(removeFavoriteStoreRequest, new IApiResult<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();

                    Log.i("getDocsCategoriesList", "yes");


                } else {
                    Log.i("getDocsCategoriesList", "no1");
//                    spLoader.dismiss();
                }

            }

            @Override
            public void onFailure() {
//                spLoader.dismiss();
                Log.i("getDocsCategoriesList", "no2");
            }

            @Override
            public void unableToConnection() {
//                spLoader.dismiss();
                Log.i("getDocsCategoriesList", "no3");
            }
        });
    }



    //متد وضعیت علاقه مندی
    private void state_favorite_store(String store_id,int position) {
//        spLoader();

        new didofoodCustomersService(context).state_favorite_store(store_id, new IApiResult<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();

                    String state = response.body();
                    if (state.equals("true")){
                        remove_favorite_store(store_id,position);
                    }else {
                        add_favorite_store(store_id);
                    }


                    Log.i("getDocsCategoriesList", "yes");


                } else {
                    Log.i("getDocsCategoriesList", "no1");
//                    spLoader.dismiss();
                }

            }

            @Override
            public void onFailure() {
//                spLoader.dismiss();
                Log.i("getDocsCategoriesList", "no2");
            }

            @Override
            public void unableToConnection() {
//                spLoader.dismiss();
                Log.i("getDocsCategoriesList", "no3");
            }
        });
    }



}
