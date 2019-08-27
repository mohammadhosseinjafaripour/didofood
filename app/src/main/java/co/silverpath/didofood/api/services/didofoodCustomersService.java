package co.silverpath.didofood.api.services;

import android.content.Context;
import android.util.Log;

import java.util.List;

import co.silverpath.didofood.api.ApiService2;
import co.silverpath.didofood.api.ServiceGenerator2;
import co.silverpath.didofood.api.models.UpdateCustomerProfileRequest;
import co.silverpath.didofood.api.models.request.AddCustomerAddressRequest;
import co.silverpath.didofood.api.models.request.AddFavoriteStoreRequest;
import co.silverpath.didofood.api.models.request.GetdavorateModel;
import co.silverpath.didofood.api.models.request.IncreaseCustomerCreditRequest;
import co.silverpath.didofood.api.models.request.RemoveFavoriteStoreRequest;
import co.silverpath.didofood.api.models.request.UpdateCustomerAddressRequest;
import co.silverpath.didofood.api.models.result.FavoriteStoresResult;
import co.silverpath.didofood.api.models.result.GetCustomerAddressesResult;
import co.silverpath.didofood.api.models.result.GetCustomerProfileInfoResult;
import co.silverpath.didofood.api.models.result.IncreaseCustomerCreditResult;
import co.silverpath.didofood.utils.SpUtils;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didofoodCustomersService {

    String token="Bearer " + "CfDJ8CwmABuyw7xPvItSPdFQDkj0fWJy45-yfUld3sfTYuH76WfvXDqwMN6cPjwKiP07IU98iLwK5RxJEe2l6cP-yEK0RmEK5FWRQFPZyTMDE443hP9nq6wzNCIgH8__ceHh_QVN4eLef7FIF3MQTXIjtWvc8hWXfSwB8JcIB3h7oqiinhrme2ut-sUyJkdSqb1PtyeAvKic5yN7GtpPJUoPg10a0vSubUGSY0663hikpCzBwgwoKUPJ32MZO0Gel_sFPlLIyTWiOUVWkfJMwNhj9J__9Vs7Cw1u5iRehBcppsn6ATHTCJpsgUtkC0qdC9OgDzbPRHYz7q1AnV27RJawQmsArzpZ2YD-LPT4-9HyqEFlfxGoV0L0ah-vDP5SrqjeCk_1nRVrKngUqc1w0_5VXKAKYfvPzRXrneUihNvsoOTlFBRqEUH1Y9HKBAtGdsQCs5j4N1ppqdbWmC1LmyePYABZU49InfGOM975zDSgM5kzCvpIkB640khYeurccsWaleWaobb_KyEnTR-PtGu2GbHqe99ujK-zT77E6YrQ2VlRbWrDJvM39ox_QLo8u4Lowq9-0q5XfvyOnxnw_e9PfmoXYrwqCoFHiCHO-ZaQCowc4_fHYTbcF5jXWaWpURaC2bLN7jXajNpwFUuruKY2lIw3XzCp1HFCctlxM0UGt3Vq7hNE6CcWe-POqfNMV1YWSg";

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






    public void get_favorite_stores(int page_number,int page_size ,final IApiResult<List<FavoriteStoresResult>> result) {
        try {
            if (SpUtils.isNetworkAvailable(context)) {
                ServiceGenerator2 serviceGenerator2 = new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
                ApiService2 apiService2 = serviceGenerator2.createService(ApiService2.class, token);


                Call<List<FavoriteStoresResult>> call = apiService2.get_favorite_stores(page_number, page_size);
                call.enqueue(new Callback<List<FavoriteStoresResult>>() {
                    @Override
                    public void onResponse(Call<List<FavoriteStoresResult>> call, Response<List<FavoriteStoresResult>> response) {

                        if (!response.isSuccessful()) {
                            /*spToast.show("خطا در برقراری ارتباط");*/
                            result.unableToConnection();
                            return;
                        }

                        if (response.code() == 200) {
                            result.onResponse(call, response, true);
                        } else {
                            result.onResponse(call, response, false);
//                        spToast.show(response.body().getMessage());
                        }

                    }

                    @Override
                    public void onFailure(Call<List<FavoriteStoresResult>> call, Throwable t) {
                        result.onFailure();
                        //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                    }
                });
            } else {
                result.unableToConnection();
                //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
            }
        }catch (Exception e)
        {
            Log.e("tg",e.toString());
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

////


    public void remove_favorite_store(RemoveFavoriteStoreRequest removeFavoriteStoreRequest, final IApiResult<Void> result) {

        try {
            if (SpUtils.isNetworkAvailable(context)) {
                ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
                ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


                Call<Void> call = apiService2.remove_favorite_store(removeFavoriteStoreRequest);
                call.enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(Call<Void> call, Response<Void> response) {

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
                    public void onFailure(Call<Void> call, Throwable t) {
                        result.onFailure();
                        //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                    }
                });
            } else {
                result.unableToConnection();
                //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
            }
        }catch (Exception e)

        {
            Log.e("tg",e.toString());
        }

    }


    ////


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
