package co.silverpath.didofood.Activity;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;


import java.util.List;

import androidx.appcompat.app.AppCompatActivity;
import co.silverpath.didofood.Config;
import co.silverpath.didofood.R;
import co.silverpath.didofood.api.models.UpdateCustomerProfileRequest;
import co.silverpath.didofood.api.models.result.FavoriteStoresResult;
import co.silverpath.didofood.api.models.result.GetCustomerProfileInfoResult;
import co.silverpath.didofood.api.services.IApiResult;
import co.silverpath.didofood.api.services.didofoodCustomersService;
import co.silverpath.didofood.zaryad_sync.GStack;
import co.silverpath.didofood.zaryad_sync.sync_props.ISyncPropLoad;
import retrofit2.Call;
import retrofit2.Response;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

public class editProfile extends AppCompatActivity implements View.OnClickListener {


    ImageView backButten, pictureOfProfile;
    RelativeLayout selectPic, acceptChange;
    TextView name, lastName, phoneNumber;
    GetCustomerProfileInfoResult GetCustomerProfileInfoResult;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.content_edit_profile);
        init();


        getProfileData();

    }


    //متدی جهت گرفتن اطلاعات پروفایل
    private void getProfileData() {
//        spLoader();
        Log.i("ZaryadDocsServicesss", "start");
        new didofoodCustomersService(this).get_customer_profile_info(new IApiResult<GetCustomerProfileInfoResult>() {
            @Override
            public void onResponse(Call<GetCustomerProfileInfoResult> call, Response<GetCustomerProfileInfoResult> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    GetCustomerProfileInfoResult = response.body();

                    name.setText("" + GetCustomerProfileInfoResult.getFirstName());
                    lastName.setText("" + GetCustomerProfileInfoResult.getLastName());
                    phoneNumber.setText("0" + GetCustomerProfileInfoResult.getUserName());


                    Glide.with(editProfile.this)
                            .load(GetCustomerProfileInfoResult.getAvatarUrl())
                            .apply(new RequestOptions()
//                                    .placeholder(R.drawable.pelato_dark)
//                                    .error(R.drawable.pelato_dark)
                                    .diskCacheStrategy(DiskCacheStrategy.ALL))
                            .into(pictureOfProfile);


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


    public void init() {
        backButten = findViewById(R.id.backButten);
        selectPic = findViewById(R.id.selectPic);
        acceptChange = findViewById(R.id.acceptChange);
        name = findViewById(R.id.name);
        lastName = findViewById(R.id.lastName);
        phoneNumber = findViewById(R.id.phoneNumber);
        pictureOfProfile = findViewById(R.id.pictureOfProfile);

        backButten.setOnClickListener(this);
        selectPic.setOnClickListener(this);
        acceptChange.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.backButten:
                finish();
                break;
            case R.id.selectPic:


                break;
            case R.id.acceptChange:
                update_customer_profile();

                break;

        }
    }


    //    متدی آپدیت پروفایل
    private void update_customer_profile() {
//        spLoader();
        UpdateCustomerProfileRequest updateCustomerProfileRequest = new UpdateCustomerProfileRequest();
        updateCustomerProfileRequest.setFirstName(name.getText().toString());
        updateCustomerProfileRequest.setLastName(lastName.getText().toString());
        updateCustomerProfileRequest.setGender(1);


        new didofoodCustomersService(this).update_customer_profile(updateCustomerProfileRequest, new IApiResult<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    String getDocsCategoriesList = response.body();

//                    Config.img_url =
                    Config.username = name.getText().toString();
                    Config.lastname = lastName.getText().toString();
//                    Config.telephone = "";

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
