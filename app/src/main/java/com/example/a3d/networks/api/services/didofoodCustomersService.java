package com.example.a3d.networks.api.services;

import android.content.Context;

import com.example.a3d.networks.api.ApiService2;
import com.example.a3d.networks.api.ServiceGenerator2;
import com.example.a3d.networks.api.models.UpdateCustomerProfileRequest;
import com.example.a3d.networks.api.models.request.AddCustomerAddressRequest;
import com.example.a3d.networks.api.models.request.AddFavoriteStoreRequest;
import com.example.a3d.networks.api.models.request.IncreaseCustomerCreditRequest;
import com.example.a3d.networks.api.models.request.UpdateCustomerAddressRequest;
import com.example.a3d.networks.api.models.result.GetCustomerAddressesResult;
import com.example.a3d.networks.api.models.result.GetCustomerProfileInfoResult;
import com.example.a3d.networks.api.models.result.IncreaseCustomerCreditResult;
import com.example.a3d.utils.SpUtils;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didofoodCustomersService {

    String token="Bearer CfDJ8JOFI015uAVLlUe4uHV9buOAHmVYG1gdOeZpUbQv0rKBe_6cDJSgbv4eLsrOnwmuHRPwGz6uDecwbfsSIkgdoM-4FFN69lJ9WD4jwxP79nj0xU5b9y4UgwnkiHmAm-uZLd43A8_LHsBDWhmv67UUNEwq693LE664iIXPLSx78RThQMuag6WjH0CTOsHsgro5ClMIS1JFKMRbOa99i-O56XSzoNpODBqGlOgiKxKu_o5T6w-0ftWTXvjDY-VhjwVc_55L1ihK07Y8vFWAaVRKppuF6ub_xrO-4dBpPdrQvvlYyRqkZjU4p59-7a0Ri3d6hWaF6OeJLSjDqZDKkpR4MM4ydd07sfvIAeiMvT02W9PLYrivWgzSnLEie-cvoPpsOIajFMETQEYuMNWFgQqqJChdwxnIeNOhptFNfrFmYyFzOTkZj-k6ea65xfZsLnSNeW9z8A1J4e_KNPpDjv6IlBdIKFDBrspIPth5JAE-6fGU8-wcOW_bChJzn7w-C2MNknqjgCD9gOj-6CJ-DkKInNL9ZT2dDk6_Hr4R4ZnAOjv0yqtNmJlcXThoK50bhvBLTqo7OjvKXZhqu9ZkQJAHjEi3spxcrFlSpOX67cvYjAl3YFXKYKJncqKjLfwpLK71ff7glu65PJlqojWjaV1AoGMmccAbBoKZ5HRRCW2GRX44SgCWll7npLR8RtMjD4vyNw";

    private Context context;


    public didofoodCustomersService(Context context) {
        this.context = context;
//        spToast = new SpToast(context, 2600, Gravity.BOTTOM);
//        spCustomToast = new SpCustomToast(context);
    }


        public void get_customer_profile_info(final IApiResult<GetCustomerProfileInfoResult> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


            Call<GetCustomerProfileInfoResult> call = apiService2.get_customer_profile_info();
            call.enqueue(new Callback<GetCustomerProfileInfoResult>() {
                @Override
                public void onResponse(Call<GetCustomerProfileInfoResult> call, Response<GetCustomerProfileInfoResult> response) {

                    if (!response.isSuccessful()){
                        /*spToast.show("خطا در برقراری ارتباط");*/
                        result.unableToConnection();
                        return;
                    }

                    if (response.code()==200) {
                        result.onResponse(call,response,true);
                    }else {
                        result.onResponse(call,response,false);
//                        spToast.show(response.body().getMessage());
                    }

                }

                @Override
                public void onFailure(Call<GetCustomerProfileInfoResult> call, Throwable t) {
                    result.onFailure();
                    //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                }
            });
        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }




    public void update_customer_profile(UpdateCustomerProfileRequest updateCustomerProfileRequest, final IApiResult<String> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


            Call<String> call = apiService2.update_customer_profile(updateCustomerProfileRequest);
            call.enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {

                    if (!response.isSuccessful()){
                        /*spToast.show("خطا در برقراری ارتباط");*/
                        result.unableToConnection();
                        return;
                    }

                    if (response.code()==200) {
                        result.onResponse(call,response,true);
                    }else {
                        result.onResponse(call,response,false);
//                        spToast.show(response.body().getMessage());
                    }

                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    result.onFailure();
                    //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                }
            });
        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }



    public void increase_customer_credit(IncreaseCustomerCreditRequest increaseCustomerCreditRequest, final IApiResult<IncreaseCustomerCreditResult> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


            Call<IncreaseCustomerCreditResult> call = apiService2.increase_customer_credit(increaseCustomerCreditRequest);
            call.enqueue(new Callback<IncreaseCustomerCreditResult>() {
                @Override
                public void onResponse(Call<IncreaseCustomerCreditResult> call, Response<IncreaseCustomerCreditResult> response) {

                    if (!response.isSuccessful()){
                        /*spToast.show("خطا در برقراری ارتباط");*/
                        result.unableToConnection();
                        return;
                    }

                    if (response.code()==200) {
                        result.onResponse(call,response,true);
                    }else {
                        result.onResponse(call,response,false);
//                        spToast.show(response.body().getMessage());
                    }

                }

                @Override
                public void onFailure(Call<IncreaseCustomerCreditResult> call, Throwable t) {
                    result.onFailure();
                    //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                }
            });
        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }





    public void add_customer_address(AddCustomerAddressRequest addCustomerAddressRequest, final IApiResult<String> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


            Call<String> call = apiService2.add_customer_address(addCustomerAddressRequest);
            call.enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {

                    if (!response.isSuccessful()){
                        /*spToast.show("خطا در برقراری ارتباط");*/
                        result.unableToConnection();
                        return;
                    }

                    if (response.code()==200) {
                        result.onResponse(call,response,true);
                    }else {
                        result.onResponse(call,response,false);
//                        spToast.show(response.body().getMessage());
                    }

                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    result.onFailure();
                    //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                }
            });
        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }






    public void get_favorite_stores( final IApiResult<String> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


            Call<String> call = apiService2.get_favorite_stores();
            call.enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {

                    if (!response.isSuccessful()){
                        /*spToast.show("خطا در برقراری ارتباط");*/
                        result.unableToConnection();
                        return;
                    }

                    if (response.code()==200) {
                        result.onResponse(call,response,true);
                    }else {
                        result.onResponse(call,response,false);
//                        spToast.show(response.body().getMessage());
                    }

                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    result.onFailure();
                    //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                }
            });
        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }



    public void add_favorite_store(AddFavoriteStoreRequest addFavoriteStoreRequest, final IApiResult<String> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


            Call<String> call = apiService2.add_favorite_store(addFavoriteStoreRequest);
            call.enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {

                    if (!response.isSuccessful()){
                        /*spToast.show("خطا در برقراری ارتباط");*/
                        result.unableToConnection();
                        return;
                    }

                    if (response.code()==200) {
                        result.onResponse(call,response,true);
                    }else {
                        result.onResponse(call,response,false);
//                        spToast.show(response.body().getMessage());
                    }

                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    result.onFailure();
                    //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                }
            });
        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }




    public void get_customer_addresses( final IApiResult<GetCustomerAddressesResult> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


            Call<GetCustomerAddressesResult> call = apiService2.get_customer_addresses();
            call.enqueue(new Callback<GetCustomerAddressesResult>() {
                @Override
                public void onResponse(Call<GetCustomerAddressesResult> call, Response<GetCustomerAddressesResult> response) {

                    if (!response.isSuccessful()){
                        /*spToast.show("خطا در برقراری ارتباط");*/
                        result.unableToConnection();
                        return;
                    }

                    if (response.code()==200) {
                        result.onResponse(call,response,true);
                    }else {
                        result.onResponse(call,response,false);
//                        spToast.show(response.body().getMessage());
                    }

                }

                @Override
                public void onFailure(Call<GetCustomerAddressesResult> call, Throwable t) {
                    result.onFailure();
                    //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                }
            });
        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }






    public void update_customer_address(UpdateCustomerAddressRequest updateCustomerAddressRequest, final IApiResult<String> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


            Call<String> call = apiService2.update_customer_address(updateCustomerAddressRequest);
            call.enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {

                    if (!response.isSuccessful()){
                        /*spToast.show("خطا در برقراری ارتباط");*/
                        result.unableToConnection();
                        return;
                    }

                    if (response.code()==200) {
                        result.onResponse(call,response,true);
                    }else {
                        result.onResponse(call,response,false);
//                        spToast.show(response.body().getMessage());
                    }

                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    result.onFailure();
                    //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                }
            });
        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }

}
