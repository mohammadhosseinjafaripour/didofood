
package co.silverpath.didofood.Activity;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.github.pwittchen.infinitescroll.library.InfiniteScrollListener;

import java.util.LinkedList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import co.silverpath.didofood.R;
import co.silverpath.didofood.amir.adapter.AdapterListAddress;
import co.silverpath.didofood.api.models.request.AddCustomerAddressRequest;
import co.silverpath.didofood.api.models.request.UpdateCustomerAddressRequest;
import co.silverpath.didofood.api.models.result.FavoriteStoresResult;
import co.silverpath.didofood.api.models.result.GetCustomerAddressesResult;
import co.silverpath.didofood.api.services.IApiResult;
import co.silverpath.didofood.api.services.didofoodCustomersService;
import io.github.inflationx.viewpump.ViewPumpContextWrapper;
import retrofit2.Call;
import retrofit2.Response;


public class AddressList extends AppCompatActivity implements View.OnClickListener{
  private static final int MAX_ITEMS_PER_REQUEST = 20;
  private static final int NUMBER_OF_ITEMS = 100;
  private static final int SIMULATED_LOADING_TIME_IN_MS = 1500;

  public Toolbar toolbar;
  public RecyclerView recyclerView;
  public ProgressBar progressBar;

  private LinearLayoutManager layoutManager;
  private List<String> items;
  private int page;

  RelativeLayout addAddress;

  @Override
  protected void attachBaseContext(Context newBase) {
    super.attachBaseContext(ViewPumpContextWrapper.wrap(newBase));
  }

  @Override
  public void onClick(View v) {
    switch (v.getId()) {
      case R.id.addAddress :

        showDialogAddAdress();
        break;

    }
  }


  protected void showDialogAddAdress(){

    Dialog dialog_AddAdress = new Dialog(this, R.style.dialogFadeStyle);
    dialog_AddAdress.requestWindowFeature(Window.FEATURE_NO_TITLE);
    dialog_AddAdress.setContentView(R.layout.dialog_add_address);
    dialog_AddAdress.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
    dialog_AddAdress.setCanceledOnTouchOutside(false);
    dialog_AddAdress.setCancelable(false);


    TextView phoneNumber = dialog_AddAdress.findViewById(R.id.phoneNumber);
    TextView lastName = dialog_AddAdress.findViewById(R.id.lastName);
    TextView address = dialog_AddAdress.findViewById(R.id.address);
    LinearLayout selectFromMap = dialog_AddAdress.findViewById(R.id.selectFromMap);
    RelativeLayout saveAddress = dialog_AddAdress.findViewById(R.id.saveAddress);

    selectFromMap.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View view) {


      }
    });

    saveAddress.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View view) {
        String adressMap =address.getText().toString();
        String phoneNumberUser =phoneNumber.getText().toString();
        String nameUser =lastName.getText().toString();
        add_customer_address(adressMap,nameUser,phoneNumberUser);
      }
    });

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


  @Override protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main_address_list);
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


    addAddress =  findViewById(R.id.addAddress);
    addAddress.setOnClickListener(this);

  }

  private void initRecyclerView() {
    layoutManager = new LinearLayoutManager(this);
    recyclerView.setHasFixedSize(true);
    recyclerView.setLayoutManager(layoutManager);
    recyclerView.setAdapter(new AdapterListAddress(items.subList(page, MAX_ITEMS_PER_REQUEST)));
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
          refreshView(recyclerView, new AdapterListAddress(itemsLocal), firstVisibleItemPosition);
        }
      }
    };
  }

  @NonNull private List<String> getItemsToBeLoaded(int start, int end) {
    List<String> newItems = items.subList(start, end);
    final List<String> oldItems = ((AdapterListAddress) recyclerView.getAdapter()).getItems();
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


  //    متدی اضافه کردن آدرس
  private void add_customer_address( String adressMap,String nameUser,String phoneNumberUser) {
//        spLoader();
    AddCustomerAddressRequest addCustomerAddressRequest = new AddCustomerAddressRequest();
    addCustomerAddressRequest.setAddress(adressMap);
    addCustomerAddressRequest.setPhone(phoneNumberUser);
//    addCustomerAddressRequest.setLatitude();
//    addCustomerAddressRequest.setLongitude();
    new didofoodCustomersService(this).add_customer_address(addCustomerAddressRequest, new IApiResult<String>() {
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


  //متد گرفتن آدرس ها
  private void get_customer_addresses() {
//        spLoader();
    new didofoodCustomersService(this).get_customer_addresses(new IApiResult<GetCustomerAddressesResult>() {
      @Override
      public void onResponse(Call<GetCustomerAddressesResult> call, Response<GetCustomerAddressesResult> response, boolean Successfull) {
        if (Successfull) {
//                    spLoader.dismiss();


          Log.i("getDocsCategoriesList", "yes");
          GetCustomerAddressesResult getDocsCategoriesList = response.body();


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


  //    متدی اضافه کردن آدرس
  private void add_customer_address() {
//        spLoader();
    AddCustomerAddressRequest addCustomerAddressRequest = null;
    new didofoodCustomersService(this).add_customer_address(addCustomerAddressRequest,new IApiResult<String>() {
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


  //اپدیت آدرس ها
  private void update_customer_address() {
//        spLoader();
    UpdateCustomerAddressRequest updateCustomerAddressRequest=null;
    new didofoodCustomersService(this).update_customer_address( updateCustomerAddressRequest, new IApiResult<String>() {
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

}
