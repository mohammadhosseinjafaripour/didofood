
package co.silverpath.didofood.Activity;

import android.Manifest;
import android.app.Activity;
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
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.github.pwittchen.infinitescroll.library.InfiniteScrollListener;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import co.silverpath.didofood.R;
import co.silverpath.didofood.amir.adapter.AdapterListAddress;
import co.silverpath.didofood.api.models.request.AddCustomerAddressRequest;
import co.silverpath.didofood.api.models.request.UpdateCustomerAddressRequest;
import co.silverpath.didofood.api.models.request.deleteUserAvatarRequest;
import co.silverpath.didofood.api.models.result.FavoriteStoresResult;
import co.silverpath.didofood.api.models.result.GetCustomerAddressesResult;
import co.silverpath.didofood.api.services.IApiResult;
import co.silverpath.didofood.api.services.didofoodCustomersService;
import co.silverpath.didofood.utils.SpCustomToast;
import io.github.inflationx.viewpump.ViewPumpContextWrapper;
import retrofit2.Call;
import retrofit2.Response;


public class AddressList extends AppCompatActivity implements View.OnClickListener{
  private static final int MAX_ITEMS_PER_REQUEST = 10;
  private static final int NUMBER_OF_ITEMS = 10;
  private static final int SIMULATED_LOADING_TIME_IN_MS = 1500;

  public Toolbar toolbar;
  public RecyclerView recyclerView;
  public ProgressBar progressBar;

  private LinearLayoutManager layoutManager;
  private List<String> items;
  private int page;

  RelativeLayout addAddress;

  Double Latitude;
  Double Longitude;
  AdapterListAddress adapter;
  List<GetCustomerAddressesResult> getDocsCategoriesList;
  SpCustomToast spCustomToast;;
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

  public boolean checkLocationPermission() {
    if (ContextCompat.checkSelfPermission(this,
            Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED) {

      // Asking user if explanation is needed
      if (ActivityCompat.shouldShowRequestPermissionRationale(this,
              Manifest.permission.ACCESS_FINE_LOCATION)) {

        // Show an explanation to the user *asynchronously* -- don't block
        // this thread waiting for the user's response! After the user
        // sees the explanation, try again to request the permission.

        //Prompt the user once explanation has been shown
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                99);


      } else {
        // No explanation needed, we can request the permission.
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                99);
      }
      return false;
    } else {
      return true;
    }
  }

  @Override
  protected void onActivityResult(int requestCode, int resultCode, Intent data) {
    if (requestCode == 55) {
      if (resultCode == Activity.RESULT_OK) {
         Latitude = Double.parseDouble(data.getStringExtra("latitude"));
         Longitude = Double.parseDouble(data.getStringExtra("longitude"));
        String locationAddress = data.getStringExtra("finalAddress");

        Log.i("locationAddress",""+Latitude);
        Log.i("locationAddress",""+Longitude);
        Log.i("locationAddress",""+locationAddress);

//        if (!"".equals(locationAddress)) {
//
//          txt_address.setText(locationAddress);
//        } else {
//          txt_address.setText("...");
//        }

      }
      if (resultCode == Activity.RESULT_CANCELED) {
        //Write your code if there's no result
      }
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
    TextView codePosty = dialog_AddAdress.findViewById(R.id.codePosty);
    TextView address = dialog_AddAdress.findViewById(R.id.address);
    TextView cancleButten = dialog_AddAdress.findViewById(R.id.cancleButten);
    LinearLayout selectFromMap = dialog_AddAdress.findViewById(R.id.selectFromMap);
    RelativeLayout saveAddress = dialog_AddAdress.findViewById(R.id.saveAddress);


    cancleButten.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View view) {
        dialog_AddAdress.dismiss();
      }
    });

    selectFromMap.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View view) {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
          if (!checkLocationPermission()) {
            return;
          }
        }

        //START MAP ACTIVITY
        Intent i = new Intent(AddressList.this, MapsActivity.class);
        startActivityForResult(i, 55);

      }
    });

    saveAddress.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View view) {
        String adressMap =address.getText().toString();
        String phoneNumberUser =phoneNumber.getText().toString();
        String codePostyUser =codePosty.getText().toString();
        add_customer_address(adressMap,codePostyUser,phoneNumberUser);
          dialog_AddAdress.dismiss();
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

    initViews();
    initRecyclerView();
    get_customer_addresses();
    setSupportActionBar(toolbar);
  }



  private void initViews() {

    recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
    progressBar = (ProgressBar) findViewById(R.id.progress_bar);

    spCustomToast =new SpCustomToast(this);
    addAddress =  findViewById(R.id.addAddress);
    addAddress.setOnClickListener(this);

  }

  private void initRecyclerView() {


    // set up the RecyclerView

  }




  //    متدی اضافه کردن آدرس
  private void add_customer_address( String adressMap,String PostalCode,String phoneNumberUser) {
//        spLoader();
    AddCustomerAddressRequest addCustomerAddressRequest = new AddCustomerAddressRequest();
    addCustomerAddressRequest.setAddress(adressMap);
    addCustomerAddressRequest.setPhone(phoneNumberUser);
    addCustomerAddressRequest.setPostalCode(PostalCode);
    addCustomerAddressRequest.setLatitude(Latitude);
    addCustomerAddressRequest.setLongitude(Longitude);

    new didofoodCustomersService(this).add_customer_address(addCustomerAddressRequest, new IApiResult<Void>() {
      @Override
      public void onResponse(Call<Void> call, Response<Void> response, boolean Successfull) {
        if (Successfull) {
//                    spLoader.dismiss();
          spCustomToast.whiteToast("ادرس با موفقیت اضافه شد");
          get_customer_addresses();
          Log.i("getDocsCategoriesList", "yes");



    } else {
      Log.i("getDocsCategoriesList", "no1");
//                    spLoader.dismiss();
          spCustomToast.redToast("عملیات با خطا مواجه شد");
    }

  }

  @Override
      public void onFailure() {
//                spLoader.dismiss();
        Log.i("getDocsCategoriesList", "no2");
    spCustomToast.redToast("عملیات با خطا مواجه شد");
      }

      @Override
      public void unableToConnection() {
//                spLoader.dismiss();
        Log.i("getDocsCategoriesList", "no3");
        spCustomToast.redToast("عملیات با خطا مواجه شد");
      }
    });
  }



  //متد گرفتن آدرس ها
  private void get_customer_addresses() {
//        spLoader();
    new didofoodCustomersService(this).get_customer_addresses(new IApiResult<List<GetCustomerAddressesResult>>() {
      @Override
      public void onResponse(Call<List<GetCustomerAddressesResult>> call, Response<List<GetCustomerAddressesResult>> response, boolean Successfull) {
        if (Successfull) {
//                    spLoader.dismiss();


          Log.i("getDocsCategoriesList", "yes");
       getDocsCategoriesList = response.body();

          recyclerView.setLayoutManager(new LinearLayoutManager(AddressList.this));
          adapter = new AdapterListAddress(AddressList.this, getDocsCategoriesList);
          recyclerView.setAdapter(adapter);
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



  public void deleteAddress(Integer idAddress){

    new didofoodCustomersService(this).delete_customer_address( idAddress, new IApiResult<Void>() {
      @Override
      public void onResponse(Call<Void> call, Response<Void> response, boolean Successfull) {
        if (Successfull) {
//                    spLoader.dismiss();

          spCustomToast.whiteToast("ادرس مورد نظر حذف شد");
          Log.i("getDocsCategoriesList", "yes");
          get_customer_addresses();
//          String getDocsCategoriesList = response.body();


        } else {
          spCustomToast.redToast("عملیات با خطا مواجه شد");
          Log.i("getDocsCategoriesList", "no1");
//                    spLoader.dismiss();
        }

      }

      @Override
      public void onFailure() {
//                spLoader.dismiss();
        spCustomToast.redToast("عملیات با خطا مواجه شد");
      }

      @Override
      public void unableToConnection() {
//                spLoader.dismiss();
        spCustomToast.redToast("عملیات با خطا مواجه شد");
      }
    });
  }


  //اپدیت آدرس ها
  public void update_customer_address(Integer Id, String adressMap,String PostalCode,String phoneNumberUser) {
//        spLoader();
    UpdateCustomerAddressRequest updateCustomerAddressRequest=new UpdateCustomerAddressRequest();
    updateCustomerAddressRequest.setId(Id);
    updateCustomerAddressRequest.setAddress(adressMap);
    updateCustomerAddressRequest.setLatitude(Latitude);
    updateCustomerAddressRequest.setLongitude(Longitude);
    updateCustomerAddressRequest.setPhone(phoneNumberUser);
    updateCustomerAddressRequest.setPostalCode(PostalCode);

    new didofoodCustomersService(this).update_customer_address( updateCustomerAddressRequest, new IApiResult<Void>() {
      @Override
      public void onResponse(Call<Void> call, Response<Void> response, boolean Successfull) {
        if (Successfull) {
//                    spLoader.dismiss();


          spCustomToast.whiteToast("عملیات با موفقیت انجام شد");


        } else {
          spCustomToast.redToast("عملیات با خطا مواجه شد");
        }

      }

      @Override
      public void onFailure() {
//                spLoader.dismiss();
        spCustomToast.redToast("عملیات با خطا مواجه شد");
      }

      @Override
      public void unableToConnection() {
//                spLoader.dismiss();
        spCustomToast.redToast("عملیات با خطا مواجه شد");
      }
    });
  }


  public void showDialogEdit(GetCustomerAddressesResult  getCustomerAddressesResult){

    Dialog dialog_AddAdress = new Dialog(this, R.style.dialogFadeStyle);
    dialog_AddAdress.requestWindowFeature(Window.FEATURE_NO_TITLE);
    dialog_AddAdress.setContentView(R.layout.dialog_update_address);
    dialog_AddAdress.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
    dialog_AddAdress.setCanceledOnTouchOutside(false);
    dialog_AddAdress.setCancelable(false);


    TextView phoneNumber = dialog_AddAdress.findViewById(R.id.phoneNumber);
    TextView codePosty = dialog_AddAdress.findViewById(R.id.codePosty);
    TextView address = dialog_AddAdress.findViewById(R.id.address);
    TextView cancleButten = dialog_AddAdress.findViewById(R.id.cancleButten);
    LinearLayout selectFromMap = dialog_AddAdress.findViewById(R.id.selectFromMap);
    RelativeLayout saveAddress = dialog_AddAdress.findViewById(R.id.saveAddress);

    if (getCustomerAddressesResult.getPhone()!=null){
      phoneNumber.setText(getCustomerAddressesResult.getPhone());
    }

    if (getCustomerAddressesResult.getAddress()!=null){
      address.setText(getCustomerAddressesResult.getAddress());
    }

    if (getCustomerAddressesResult.getPostalCode()!=null){
      codePosty.setText(getCustomerAddressesResult.getPostalCode());
    }

    cancleButten.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View view) {
        dialog_AddAdress.dismiss();
      }
    });

    selectFromMap.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View view) {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
          if (!checkLocationPermission()) {
            return;
          }
        }

        //START MAP ACTIVITY
        Intent i = new Intent(AddressList.this, MapsActivity.class);
        startActivityForResult(i, 55);

      }
    });

    saveAddress.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View view) {
        String adressMap =address.getText().toString();
        String phoneNumberUser =phoneNumber.getText().toString();
        String codePostyUser =codePosty.getText().toString();
        update_customer_address(getCustomerAddressesResult.getId(),adressMap,codePostyUser,phoneNumberUser);
        dialog_AddAdress.dismiss();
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

}
