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

    String token="Bearer " + "CfDJ8F4zdirI9nRPnqMpRpe_okiTHTNaVwE6M1Uld1qRzbblK9pS4UjwYPUCwRa17EB140sN6g4wXMjEyGxKsM5JE0l6TuUtntVsGDjFxQIfyFlL7Z2BLj3nUVCOof2dXU18mT0KAu_rRa5gMJ5JmY9x4uPVIjprpqrMn_uHGXqvpElMwUeNlw6jqlr52SfMFrmvn7IMeePlaVaVtwCsBwPDdtmq4yem4pZuV8QHio08S4oHtfiZnqTgzqAKPez9hSZBAkSHfvEUObK1Nu6AUgIsyxpkODuNRpoQxmSV-dNHQpPMq12P_ad2g_1m2xhOZRwd_qplhWza1Sue-tDTXs1OQDEHRx1mzty9kv-PWMLc4gFKTcQajrdtWQY4O1U5ljbgNHwaQJ5Q6swGLHAMqAF4ZksFXoFMSmxIHcrMnnHzxZb86q16hUVx1ZDEoVtwuiF1xVacrO0-nTNMSf706Ravfs-u6NTXODGXCaslp2v_L9Y4MqDWBejgzo-QI_YiF-3akP3XhmmwYQWoGZjL7E8ad3KjKhDsRvzwRUcOmjriPuoqQpuTJctyMlPqc_7RBGFfVo08yQ_KNgUsasRKLQBX_8BcnIkYL06cuy4DEfZ5sMw2RlzmZdI1lEupO_LDqUHeCrUTNR24eBdMpQ0chswI-SxA3vMBargD6XNS-yz6bDj3sSq4H2ymo1zUS5re58pKYw";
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






    public void get_favorite_stores(int page_number,int page_size ,final IApiResult<FavoriteStoresResult> result) {
        try {
            if (SpUtils.isNetworkAvailable(context)) {
                ServiceGenerator2 serviceGenerator2 = new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
                ApiService2 apiService2 = serviceGenerator2.createService(ApiService2.class, token);


                Call<FavoriteStoresResult> call = apiService2.get_favorite_stores(page_number, page_size);
                call.enqueue(new Callback<FavoriteStoresResult>() {
                    @Override
                    public void onResponse(Call<FavoriteStoresResult> call, Response<FavoriteStoresResult> response) {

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
                    public void onFailure(Call<FavoriteStoresResult> call, Throwable t) {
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
    public void state_favorite_store(String store_id, final IApiResult<String> result) {

        try {
            if (SpUtils.isNetworkAvailable(context)) {
                ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
                ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


                Call<String> call = apiService2.check_favorite_stores(store_id);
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
        }catch (Exception e)

        {
            Log.e("tg",e.toString());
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
