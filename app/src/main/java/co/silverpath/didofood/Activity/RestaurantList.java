
package co.silverpath.didofood.Activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import co.silverpath.didofood.R;
import com.github.pwittchen.infinitescroll.library.InfiniteScrollListener;

import java.util.LinkedList;
import java.util.List;

import co.silverpath.didofood.amir.adapter.AdapterListRestaurant;
import io.github.inflationx.viewpump.ViewPumpContextWrapper;


public class RestaurantList extends AppCompatActivity implements View.OnClickListener{
  private static final int MAX_ITEMS_PER_REQUEST = 20;
  private static final int NUMBER_OF_ITEMS = 100;
  private static final int SIMULATED_LOADING_TIME_IN_MS = 1500;

  public Toolbar toolbar;
  public RecyclerView recyclerView;
  public ProgressBar progressBar;

  private LinearLayoutManager layoutManager;
  private List<String> items;
  private int page;

  ImageView backButten,searchButten;

  CardView reserverCardView,orderButtenCardView;

  TextView textButtenRezerve,textButtenOrder;
  @Override
  protected void attachBaseContext(Context newBase) {
    super.attachBaseContext(ViewPumpContextWrapper.wrap(newBase));
  }


  @Override protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main_restoran);

    this.items = createItems();
    initViews();
    initRecyclerView();
    setSupportActionBar(toolbar);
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
    backButten = findViewById(R.id.backButten);
    searchButten =  findViewById(R.id.searchButten);
    reserverCardView =  findViewById(R.id.reserverCardView);
    orderButtenCardView =  findViewById(R.id.orderButtenCardView);
    textButtenRezerve =  findViewById(R.id.textButtenRezerve);
    textButtenOrder =  findViewById(R.id.textButtenOrder);

    backButten.setOnClickListener(this);
    searchButten.setOnClickListener(this);
    reserverCardView.setOnClickListener(this);
    orderButtenCardView.setOnClickListener(this);

  }

  private void initRecyclerView() {
    layoutManager = new LinearLayoutManager(this);
    recyclerView.setHasFixedSize(true);
    recyclerView.setLayoutManager(layoutManager);
    recyclerView.setAdapter(new AdapterListRestaurant(items.subList(page, MAX_ITEMS_PER_REQUEST)));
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
          refreshView(recyclerView, new AdapterListRestaurant(itemsLocal), firstVisibleItemPosition);
        }
      }
    };
  }

  @NonNull private List<String> getItemsToBeLoaded(int start, int end) {
    List<String> newItems = items.subList(start, end);
    final List<String> oldItems = ((AdapterListRestaurant) recyclerView.getAdapter()).getItems();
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

      case R.id.backButten:
        finish();
        break;

      case R.id.searchButten:
        Intent intentIdbuttenGetRezerve = new Intent(RestaurantList.this, RestaurantListSearch.class);
        startActivity(intentIdbuttenGetRezerve);
        break;

      case R.id.reserverCardView:
        reserverCardView.setCardBackgroundColor((Color.parseColor("#424c72")));
        orderButtenCardView.setCardBackgroundColor((Color.parseColor("#ffffff")));
        textButtenRezerve.setTextColor((Color.parseColor("#ffffff")));
        textButtenOrder.setTextColor((Color.parseColor("#80444343")));

        break;

      case R.id.orderButtenCardView:
        reserverCardView.setCardBackgroundColor((Color.parseColor("#ffffff")));
        orderButtenCardView.setCardBackgroundColor((Color.parseColor("#424c72")));

        textButtenRezerve.setTextColor((Color.parseColor("#80444343")));
        textButtenOrder.setTextColor((Color.parseColor("#ffffff")));
        break;

    }
  }
}
