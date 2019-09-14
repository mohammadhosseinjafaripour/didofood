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
import co.silverpath.didofood.api.models.request.deleteUserAvatarRequest;
import co.silverpath.didofood.api.models.result.FavoriteStoresResult;
import co.silverpath.didofood.api.models.result.GetCustomerAddressesResult;
import co.silverpath.didofood.api.models.result.GetCustomerProfileInfoResult;
import co.silverpath.didofood.api.models.result.IncreaseCustomerCreditResult;
import co.silverpath.didofood.preference.SharedPreference;
import co.silverpath.didofood.utils.SpUtils;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didofoodCustomersService {

//    String token = "bearer "+ SharedPreference.getInstance().getAccessToken();
    String token = "bearer "+
 "CfDJ8NJstiBTujBElJrZwNDtnfJ_NVwnUrfi_jelvxhOjJLF9dGQYTuiKULv9Dt_u6y7XzG2-zVsqn6K8vWf78WjMfOeCxh0lLmYD_f74OEWGd6guMgoGHYRyoyRT8u2txiOlhVEi0JDqm5VFg50xv0Jqm-YSgQJaLVcmxDUTDNVHMgvbOuSX0Ucdc2Hlp9qvyGd-9mjqyf5wijFHa-41n42iCpmS2KVpokli-f_a78aj0A8Lpgjjl8HCYVd6ZVkTFTf4Pl8snUcDVf8c7WMdEthetqwTlzuO1HJOJ-xOsK--bYHJNNd8-MviVQT45FM71nREFUaa4HhzVzZuNhOc5eMFOWHZP6xYEe64tz9KBgh8wQMfxNJiCAiQLNk4UGynf0-Apr34s920MpZGA7XD9BxkO2wuj4tqHqVxbNO7tBxGCz3in_7jUqq4kl-GyNGq2KOjMwxTga3KMfdSf9wTdEmjofEOHksDpKobGbKJaJCmS3lapWa_7z4YRjPMRFXdFGxxq1dlBjO703_qcuKlJo_w1HfkR4cFEKjiRwi0SZ69W1PhvN1pMgWxRu161v69Bv1GOvb1S8zSTEkCiQ4Z6ga6UzEEsSBZT8q0w21aIdwz4urMyicnnszfvHApwt2QPkxDUHGGpMkJpWkmQv-8LfVqhrDiop9XJc3FlIV_KRgEZUkiB8vkklJQaYVbDdq5swWjw";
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





    public void add_customer_address(AddCustomerAddressRequest addCustomerAddressRequest, final IApiResult<Void> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


            Call<Void> call = apiService2.add_customer_address(addCustomerAddressRequest);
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
    


    public void get_customer_addresses( final IApiResult<List<GetCustomerAddressesResult>> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


            Call<List<GetCustomerAddressesResult>> call = apiService2.get_customer_addresses();
            call.enqueue(new Callback<List<GetCustomerAddressesResult>>() {
                @Override
                public void onResponse(Call<List<GetCustomerAddressesResult>> call, Response<List<GetCustomerAddressesResult>> response) {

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
                public void onFailure(Call<List<GetCustomerAddressesResult>> call, Throwable t) {
                    result.onFailure();
                    //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                }
            });
        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }






    public void update_customer_address(UpdateCustomerAddressRequest updateCustomerAddressRequest, final IApiResult<Void> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


            Call<Void> call = apiService2.update_customer_address(updateCustomerAddressRequest);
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
    }





    public void delete_customer_address(Integer id, final IApiResult<Void> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


            Call<Void> call = apiService2.delete_customer_address(id);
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
    }


}
