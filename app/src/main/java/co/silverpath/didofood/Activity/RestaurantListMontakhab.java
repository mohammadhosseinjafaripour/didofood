
package co.silverpath.didofood.Activity;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;


import com.github.pwittchen.infinitescroll.library.InfiniteScrollListener;

import java.util.LinkedList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import co.silverpath.didofood.R;
import co.silverpath.didofood.amir.adapter.AdapterListRestaurantMontakhab;
import co.silverpath.didofood.api.models.request.AddFavoriteStoreRequest;
import co.silverpath.didofood.api.models.request.RemoveFavoriteStoreRequest;
import co.silverpath.didofood.api.models.result.FavoriteStoresResult;
import co.silverpath.didofood.api.services.IApiResult;
import co.silverpath.didofood.api.services.didofoodCustomersService;
import io.github.inflationx.viewpump.ViewPumpContextWrapper;
import retrofit2.Call;
import retrofit2.Response;


public class RestaurantListMontakhab extends AppCompatActivity implements View.OnClickListener {
  private static final int MAX_ITEMS_PER_REQUEST = 10;
  private static final int NUMBER_OF_ITEMS = 100;
  private static final int SIMULATED_LOADING_TIME_IN_MS = 1500;

  public Toolbar toolbar;
  public RecyclerView recyclerView;
  public ProgressBar progressBar;

  private LinearLayoutManager layoutManager;
  private List<String> items;
  private int page;
  ImageView buttenBack;
  int posion = 1;
  AdapterListRestaurantMontakhab adapter;
  List<FavoriteStoresResult> favoriteStoresResults;
  List<FavoriteStoresResult> favoriteStoresResults2;

  @Override
  protected void attachBaseContext(Context newBase) {
    super.attachBaseContext(ViewPumpContextWrapper.wrap(newBase));
  }


  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main_restoran_montakhab);
    initViews();

//    this.items = createItems();
    get_favorite_stores(1);
    remove_favorite_store();
    setSupportActionBar(toolbar);
  }


  //متدی گرفتن لیست علاقه مندی ها
  private void get_favorite_stores(int po) {
//        spLoader();

    new didofoodCustomersService(this).get_favorite_stores(po, 10, new IApiResult<List<FavoriteStoresResult>>() {
      @Override
      public void onResponse(Call<List<FavoriteStoresResult>> call, Response<List<FavoriteStoresResult>> response, boolean Successfull) {
        if (Successfull) {
//                    spLoader.dismiss();


//          Log.i("getDocsCategoriesList", "yes");
          favoriteStoresResults = response.body();
//          items =response.body();
          initRecyclerView();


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


  private List<FavoriteStoresResult> get_favorite_stores2(int po) {
//        spLoader();

    new didofoodCustomersService(this).get_favorite_stores(po, 10, new IApiResult<List<FavoriteStoresResult>>() {
      @Override
      public void onResponse(Call<List<FavoriteStoresResult>> call, Response<List<FavoriteStoresResult>> response, boolean Successfull) {
        if (Successfull) {
//                    spLoader.dismiss();


          favoriteStoresResults2= response.body();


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
    return favoriteStoresResults2;
  }

  //متدی اضافه گردن به لیست علاقه مندی ها
  private void add_favorite_store() {
//        spLoader();
    AddFavoriteStoreRequest addFavoriteStoreRequest = null;
    new didofoodCustomersService(this).add_favorite_store(addFavoriteStoreRequest, new IApiResult<String>() {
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
  private void remove_favorite_store() {
//        spLoader();
    RemoveFavoriteStoreRequest removeFavoriteStoreRequest = new RemoveFavoriteStoreRequest();
    removeFavoriteStoreRequest.setStoreId("1");
    new didofoodCustomersService(this).remove_favorite_store(removeFavoriteStoreRequest, new IApiResult<Void>() {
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




  private static List<String> createItems() {
    List<String> itemsLocal = new LinkedList<>();
    for (int i = 0; i < NUMBER_OF_ITEMS; i++) {
      String prefix = i < 10 ? "0" : "";
      itemsLocal.add("رستوران ملل".concat(prefix).concat(String.valueOf(i)));
    }
    return itemsLocal;
  }

  private void initViews() {

    recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
    progressBar = (ProgressBar) findViewById(R.id.progress_bar);
    buttenBack = findViewById(R.id.buttenBackMontkhab);
    buttenBack.setOnClickListener(this);
  }

  private void initRecyclerView() {
    layoutManager = new LinearLayoutManager(this);
    recyclerView.setHasFixedSize(true);
    recyclerView.setLayoutManager(layoutManager);
    adapter = new AdapterListRestaurantMontakhab(favoriteStoresResults);
    recyclerView.setAdapter(adapter);
    recyclerView.addOnScrollListener(createInfiniteScrollListener());
  }

  @NonNull
  private InfiniteScrollListener createInfiniteScrollListener() {
    return new InfiniteScrollListener(MAX_ITEMS_PER_REQUEST, layoutManager) {
      @Override
      public void onScrolledToEnd(final int firstVisibleItemPosition) {
        simulateLoading();
        int start = ++page * MAX_ITEMS_PER_REQUEST;
        final boolean allItemsLoaded = start >= items.size();
        if (allItemsLoaded) {
          progressBar.setVisibility(View.GONE);

        } else {
                    /*int end = start + MAX_ITEMS_PER_REQUEST;
                    final List<String> itemsLocal = getItemsToBeLoaded(start, end);
                    refreshView(recyclerView, new AdapterListRestaurantMontakhab(itemsLocal), firstVisibleItemPosition);
               */

          posion++;

          List<FavoriteStoresResult> data =  get_favorite_stores2 (posion);
          for (int i = 0; i <data.size() ; i++) {
            adapter.addItem(data.get(i));
          }

        }
      }
    };
  }

   /* @NonNull
    private List<String> getItemsToBeLoaded(int start, int end) {
        List<String> newItems = items.subList(start, end);
        final List<String> oldItems = ((AdapterListRestaurantMontakhab) recyclerView.getAdapter()).getItems();
        final List<String> itemsLocal = new LinkedList<>();
        itemsLocal.addAll(oldItems);
        itemsLocal.addAll(newItems);
        return itemsLocal;
    }*/

  /**
   * WARNING! This method is only for demo purposes!
   * Don't do anything like that in your regular project!
   */
  private void simulateLoading() {
    new AsyncTask<Void, Void, Void>() {
      @Override
      protected void onPreExecute() {
        progressBar.setVisibility(View.VISIBLE);
      }

      @Override
      protected Void doInBackground(Void... params) {
        try {
          Thread.sleep(SIMULATED_LOADING_TIME_IN_MS);
        } catch (InterruptedException e) {
          Log.e("MainActivity", e.getMessage());
        }
        return null;
      }

      @Override
      protected void onPostExecute(Void param) {
        progressBar.setVisibility(View.GONE);
      }
    }.execute();
  }


  @Override
  public void onClick(View view) {
    switch (view.getId()) {
      case R.id.buttenBackMontkhab:
        finish();
        break;

    }
  }
}
