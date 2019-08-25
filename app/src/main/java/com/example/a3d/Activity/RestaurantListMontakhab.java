
package com.example.a3d.Activity;

import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;

import com.example.a3d.R;
import com.example.a3d.amir.adapter.AdapterListRestaurant;
import com.example.a3d.amir.adapter.AdapterListRestaurantMontakhab;
import com.example.a3d.networks.api.models.request.AddFavoriteStoreRequest;
import com.example.a3d.networks.api.services.IApiResult;
import com.example.a3d.networks.api.services.didofoodCustomersService;
import com.github.pwittchen.infinitescroll.library.InfiniteScrollListener;

import java.util.LinkedList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import io.github.inflationx.viewpump.ViewPumpContextWrapper;
import retrofit2.Call;
import retrofit2.Response;


public class RestaurantListMontakhab extends AppCompatActivity implements View.OnClickListener{
  private static final int MAX_ITEMS_PER_REQUEST = 20;
  private static final int NUMBER_OF_ITEMS = 100;
  private static final int SIMULATED_LOADING_TIME_IN_MS = 1500;

  public Toolbar toolbar;
  public RecyclerView recyclerView;
  public ProgressBar progressBar;

  private LinearLayoutManager layoutManager;
  private List<String> items;
  private int page;
  ImageView buttenBack;

  @Override
  protected void attachBaseContext(Context newBase) {
    super.attachBaseContext(ViewPumpContextWrapper.wrap(newBase));
  }


  @Override protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main_restoran_montakhab);
//    this.items = createItems();

    get_favorite_stores();

    setSupportActionBar(toolbar);
  }


  //متدی گرفتن لیست علاقه مندی ها
  private void get_favorite_stores() {
//        spLoader();

    new didofoodCustomersService(this).get_favorite_stores(new IApiResult<String>() {
      @Override
      public void onResponse(Call<String> call, Response<String> response, boolean Successfull) {
        if (Successfull) {
//                    spLoader.dismiss();


//          Log.i("getDocsCategoriesList", "yes");
//          String getDocsCategoriesList = response.body();
//          items =response.body();
          initViews();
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

  //متدی اضافه گردن به لیست علاقه مندی ها
  private void add_favorite_store() {
//        spLoader();
    AddFavoriteStoreRequest addFavoriteStoreRequest = null;
    new didofoodCustomersService(this).add_favorite_store(addFavoriteStoreRequest ,  new IApiResult<String>() {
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
    buttenBack =  findViewById(R.id.buttenBackMontkhab);
    buttenBack.setOnClickListener(this);
  }

  private void initRecyclerView() {
    layoutManager = new LinearLayoutManager(this);
    recyclerView.setHasFixedSize(true);
    recyclerView.setLayoutManager(layoutManager);
    recyclerView.setAdapter(new AdapterListRestaurantMontakhab(items.subList(page, MAX_ITEMS_PER_REQUEST)));
    recyclerView.addOnScrollListener(createInfiniteScrollListener());
  }

  @NonNull private InfiniteScrollListener createInfiniteScrollListener() {
    return new InfiniteScrollListener(MAX_ITEMS_PER_REQUEST, layoutManager) {
      @Override public void onScrolledToEnd(final int firstVisibleItemPosition) {
        simulateLoading();
        int start = ++page * MAX_ITEMS_PER_REQUEST;
        final boolean allItemsLoaded = start >= items.size();
        if (allItemsLoaded) {
          progressBar.setVisibility(View.GONE);
        } else {
          int end = start + MAX_ITEMS_PER_REQUEST;
          final List<String> itemsLocal = getItemsToBeLoaded(start, end);
          refreshView(recyclerView, new AdapterListRestaurantMontakhab(itemsLocal), firstVisibleItemPosition);
        }
      }
    };
  }

  @NonNull private List<String> getItemsToBeLoaded(int start, int end) {
    List<String> newItems = items.subList(start, end);
    final List<String> oldItems = ((AdapterListRestaurantMontakhab) recyclerView.getAdapter()).getItems();
    final List<String> itemsLocal = new LinkedList<>();
    itemsLocal.addAll(oldItems);
    itemsLocal.addAll(newItems);
    return itemsLocal;
  }

  /**
   * WARNING! This method is only for demo purposes!
   * Don't do anything like that in your regular project!
   */
  private void simulateLoading() {
    new AsyncTask<Void, Void, Void>() {
      @Override protected void onPreExecute() {
        progressBar.setVisibility(View.VISIBLE);
      }

      @Override protected Void doInBackground(Void... params) {
        try {
          Thread.sleep(SIMULATED_LOADING_TIME_IN_MS);
        } catch (InterruptedException e) {
          Log.e("MainActivity", e.getMessage());
        }
        return null;
      }

      @Override protected void onPostExecute(Void param) {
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
