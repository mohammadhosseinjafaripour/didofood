
package co.silverpath.didofood.Activity;

import android.Manifest;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import co.silverpath.didofood.MainActivity;
import co.silverpath.didofood.R;
import com.github.pwittchen.infinitescroll.library.InfiniteScrollListener;
import com.isapanah.awesomespinner.AwesomeSpinner;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import co.silverpath.didofood.amir.adapter.AdapterListRestaurantMontakhab;
import co.silverpath.didofood.amir.adapter.AdapterListRestaurantSearch;
import co.silverpath.didofood.amir.adapter.Kind_foot_resturan_Adapter;
import co.silverpath.didofood.amir.model_fake.ProvidersKindOfFood;
import co.silverpath.didofood.api.models.result.FavoriteStoresResult;
import co.silverpath.didofood.api.models.result.KindOfFoodResult;
import co.silverpath.didofood.api.models.result.StoreList;
import co.silverpath.didofood.api.services.IApiResult;
import co.silverpath.didofood.api.services.didofoodCustomersService;
import co.silverpath.didofood.api.services.didofoodStore;
import co.silverpath.didofood.utils.SpCustomToast;
import co.silverpath.didofood.utils.SpOnItemTouchListener;
import io.github.inflationx.viewpump.ViewPumpContextWrapper;
import ir.hamsaa.RtlMaterialSpinner;
import retrofit2.Call;
import retrofit2.Response;


public class RestaurantListSearch extends AppCompatActivity implements View.OnClickListener {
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
  List<StoreList> favoriteStoresResults;
  List<StoreList> favoriteStoresResults2;

  RelativeLayout filterButten;
  List<ProvidersKindOfFood> kindOfFoodListResturans= new ArrayList<>();;
  Kind_foot_resturan_Adapter kind_foot_resturan_Adapter;

  RecyclerView kind_resuran_resturan_recy;

  SpCustomToast spCustomToast;;

  @Override
  protected void attachBaseContext(Context newBase) {
    super.attachBaseContext(ViewPumpContextWrapper.wrap(newBase));
  }


  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main_restoran_search);
    initViews();
    spCustomToast =new SpCustomToast(this);
//    this.items = createItems();
    get_favorite_stores(1);
    setSupportActionBar(toolbar);
  }


  //متدی گرفتن لیست علاقه مندی ها
  private void get_favorite_stores(int po) {
//        spLoader();

    new didofoodCustomersService(this).get_favorite_stores(po, 10, new IApiResult<FavoriteStoresResult>() {
      @Override
      public void onResponse(Call<FavoriteStoresResult> call, Response<FavoriteStoresResult> response, boolean Successfull) {
        if (Successfull) {
//                    spLoader.dismiss();

          FavoriteStoresResult favoriteStoresResultFake = response.body();
//          Log.i("getDocsCategoriesList", "yes");
          favoriteStoresResults = favoriteStoresResultFake.getStoreList();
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


  private List<StoreList> get_favorite_stores2(int po) {
//        spLoader();

    new didofoodCustomersService(this).get_favorite_stores(po, 10, new IApiResult<FavoriteStoresResult>() {
      @Override
      public void onResponse(Call<FavoriteStoresResult> call, Response<FavoriteStoresResult> response, boolean Successfull) {
        if (Successfull) {
//                    spLoader.dismiss();

          FavoriteStoresResult favoriteStoresResultFake = response.body();
          favoriteStoresResults2 = favoriteStoresResultFake.getStoreList();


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
    filterButten = findViewById(R.id.filterButten);
//    buttenBack = findViewById(R.id.buttenBackMontkhab);
    filterButten.setOnClickListener(this);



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

          List<StoreList> data = get_favorite_stores2(posion);
          for (int i = 0; i < data.size(); i++) {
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

      case R.id.filterButten:
//        fillterSearch();
        spCustomToast.redToast("به اینترنت متصل نمی باشید");
        break;

    }
  }



  private void GetKindOfResturanInDialog() {

//        spLoader();
    new didofoodStore(this).get_store_types(new IApiResult<List<KindOfFoodResult>>() {
      @Override
      public void onResponse(Call<List<KindOfFoodResult>> call, Response<List<KindOfFoodResult>> response, boolean Successfull) {
        if (Successfull) {
//                    spLoader.dismiss();


          Log.i("getDocsCategoriesList", "yes");
          List<KindOfFoodResult> kindOfFoods = response.body();


          // prepared arraylist and passed it to the Adapter class
          ArrayList<String> title = new ArrayList<>();
          ArrayList<Integer> id = new ArrayList<>();
          ArrayList<Integer> uri = new ArrayList<>();
          for (int i = 0; i < kindOfFoods.size(); i++) {
            if (kindOfFoods.get(i).getTitle().length() != 0) {
              title.add(kindOfFoods.get(i).getTitle());
              id.add(kindOfFoods.get(i).getId());
              uri.add(R.drawable.ic_cube);
            }
          }


          for (int i = 0; i < title.size(); i++) {
            ProvidersKindOfFood providersKindOfFood = new ProvidersKindOfFood("" + i, "" + title.get(i), uri.get(i));
            kindOfFoodListResturans.add(providersKindOfFood);
          }
//
          kind_resuran_resturan_recy.setAdapter(kind_foot_resturan_Adapter = new Kind_foot_resturan_Adapter(kindOfFoodListResturans, RestaurantListSearch.this));

          kind_resuran_resturan_recy.scrollToPosition(kindOfFoodListResturans.size() - 1);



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

  protected void fillterSearch() {

    Dialog dialog_AddAdress = new Dialog(this, R.style.dialogFadeStyle);
    dialog_AddAdress.requestWindowFeature(Window.FEATURE_NO_TITLE);
    dialog_AddAdress.setContentView(R.layout.dialog_filter);
    dialog_AddAdress.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
    dialog_AddAdress.setCanceledOnTouchOutside(false);
    dialog_AddAdress.setCancelable(false);

    TextView cancleButten = dialog_AddAdress.findViewById(R.id.cancleButten);

    GetKindOfResturanInDialog();

//    AwesomeSpinner my_spinner = (AwesomeSpinner) dialog_AddAdress.findViewById(R.id.my_spinner);
//    List<String> categories = new ArrayList<String>();
//    categories.add("Automobile");
//    categories.add("Automobile");
//    categories.add("Automobile");
//    categories.add("Automobile");
//    categories.add("Automobile");
//    categories.add("Ariplane");
//
//    ArrayAdapter<String> categoriesAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, categories);
//
//    my_spinner.setAdapter(categoriesAdapter);


    kind_resuran_resturan_recy = dialog_AddAdress.findViewById(R.id.kind_store_recyAsli);
    kind_resuran_resturan_recy.setLayoutManager(new LinearLayoutManager(RestaurantListSearch.this, LinearLayoutManager.HORIZONTAL, false));
    kind_resuran_resturan_recy.addOnItemTouchListener(new SpOnItemTouchListener());



    dialog_AddAdress.show();

    dialog_AddAdress.setOnKeyListener(new Dialog.OnKeyListener() {

      @Override
      public boolean onKey(DialogInterface arg0, int keyCode,
                           KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
          dialog_AddAdress.dismiss();
        }
        return true;
      }
    });
  }



}
