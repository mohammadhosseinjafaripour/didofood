
package co.silverpath.didofood.Activity;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import co.silverpath.didofood.R;

import com.github.pwittchen.infinitescroll.library.InfiniteScrollListener;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import co.silverpath.didofood.amir.adapter.AdapterListRestaurantNotificationList;
import co.silverpath.didofood.api.models.result.KindOfFood;
import co.silverpath.didofood.api.models.result.NotificationList;
import co.silverpath.didofood.api.models.result.NotificationList_;
import co.silverpath.didofood.api.services.IApiResult;
import co.silverpath.didofood.api.services.didfoodNotificationService;
import co.silverpath.didofood.api.services.didofoodCategoryService;
import io.github.inflationx.viewpump.ViewPumpContextWrapper;
import retrofit2.Call;
import retrofit2.Response;


public class NotificationListActivity extends AppCompatActivity implements View.OnClickListener {
    private static int MAX_ITEMS_PER_REQUEST = 7;
    private static int NUMBER_OF_ITEMS = 100;
    private static int SIMULATED_LOADING_TIME_IN_MS = 1500;

    public Toolbar toolbar;
    public RecyclerView recyclerView;
    public ProgressBar progressBar;

    private LinearLayoutManager layoutManager;
    private List<String> items;
    private AdapterListRestaurantNotificationList NotificationListAdapter = null;
    private int page;
    ImageView buttenBack;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(ViewPumpContextWrapper.wrap(newBase));
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);
        //this.items = createItems();
        initViews();
        initRecyclerView();
        setSupportActionBar(toolbar);

        getProfileData(1, 5);
    }

    private void initViews() {

        recyclerView = findViewById(R.id.recycler_view);
        progressBar = findViewById(R.id.progress_bar);
        buttenBack = findViewById(R.id.buttenBackMontkhab);
        buttenBack.setOnClickListener(this);
    }

    private void initRecyclerView() {
        layoutManager = new LinearLayoutManager(this);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(layoutManager);
        // recyclerView.setAdapter(new AdapterListRestaurantNotificationList(items.subList(page, MAX_ITEMS_PER_REQUEST)));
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
                    int end = start + MAX_ITEMS_PER_REQUEST;
                    final List<String> itemsLocal = getItemsToBeLoaded(start, end);
                    // refreshView(recyclerView, new AdapterListRestaurantNotificationList(itemsLocal), firstVisibleItemPosition);
                }
            }
        };
    }

    @NonNull
    private List<String> getItemsToBeLoaded(int start, int end) {
        List<String> newItems = items.subList(start, end);
        // final List<String> oldItems = ((AdapterListRestaurantNotificationList) recyclerView.getAdapter()).getItems();
        final List<String> itemsLocal = new LinkedList<>();
        //itemsLocal.addAll(oldItems);
        itemsLocal.addAll(newItems);
        return itemsLocal;
    }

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


    private void getProfileData(int page_number, int page_size) {
//        spLoader();
        try {


            new didfoodNotificationService(this).getNotification(new IApiResult<co.silverpath.didofood.api.models.result.NotificationList>() {
                @Override
                public void onResponse(Call<co.silverpath.didofood.api.models.result.NotificationList> call, Response<co.silverpath.didofood.api.models.result.NotificationList> response, boolean Successfull) {
                    if (Successfull) {
//                    spLoader.dismiss();


                        Log.i("getDocsCategoriesList", "yes");
                        NotificationList notificationLists = response.body();
                        List<NotificationList_> notificationList_ = new ArrayList<>();
                        Integer count = 0;
                        count = notificationLists.getCountAll();
                        for (int i = 0; i < count; i++) {
                            notificationList_ = notificationLists.getNotificationList();
                        }
                        NotificationListAdapter = new AdapterListRestaurantNotificationList(notificationList_, NotificationListActivity.this);
                        recyclerView.setAdapter(NotificationListAdapter);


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
            }, page_number, page_size);
        } catch (Exception e) {

        }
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
