package co.silverpath.didofood.api.services;

import android.content.Context;

import java.util.List;

import co.silverpath.didofood.api.ApiService;
import co.silverpath.didofood.api.ApiService2;
import co.silverpath.didofood.api.ServiceGenerator2;
import co.silverpath.didofood.api.models.request.FilterStoreFilterStoreResult;
import co.silverpath.didofood.api.models.request.InsertUserAvatarRequest;
import co.silverpath.didofood.api.models.request.RequestFilterStore;
import co.silverpath.didofood.api.models.request.RequestGetStoreList;
import co.silverpath.didofood.api.models.result.GetStoreListResult;
import co.silverpath.didofood.api.models.result.KindOfFoodResult;
import co.silverpath.didofood.preference.SharedPreference;
import co.silverpath.didofood.utils.SpUtils;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didofoodStore {


    private Context context;
    String token = "bearer CfDJ8Brs_uCu1fFKorI5056GbHg-vMX9kHCYBGdYH5TKVDLXQvs6E3urMVMYonfsUwSe6sinHkOjjEaA9m1EVe55XyLStr2_boWsNcDx4J63rUg58S60DP4w1GeAZdoIbPYtjM_LAQLNjWqe3fAw3hw-NLCQIXgR_3wZayKcgzVf1yihD1miOvYPDXUlP0oTbhuO1mZ1GYMy-4KEAS9EL-c2P0Goacwki0BmLMr7UZJg0wyXI7qvajQuPrZEXuboehBu2gmuhPwuKhbvN33zinTqIpbEX9fcdXPj9tXYthXFQmk--lNDpmF0Isxb-nJJMdGqqNXXNYpLZX6TrJ7wMbrffgpfycXL0MRFAn-Bh_CX7h-2rEja2eTV0tYY4fRbLl7Yp_zY53jgrWhr9BcfQC6rey1k3q0MEfz1p7_jm0AssEDHvE8HPHaTN0EcdGnYfNlunyvsAGOndRjiKB0FZiOukYDDB5KZQUmIzHx9FPoZ1krGKpQquPuvbrJ8EmMe8_2w0STD95CFn7kxY3DzHDX5mYXNWvu-RbdZlNrHheuuKV2UXehps1jToz3rQ7JJOW6CnxoiAZp1goJXrxeLASHjUtQq2-GYYk4IQP8E8LITMecIbFTqmZ8RoIWfsRgqIjc32X4W-fqO-uKYERpy6a7O3R2CUCAfgagRryIE0N0Albi0c2k_0gFzrm4oPoAKLXV-2A";
              public didofoodStore(Context context) {
        this.context = context;
//        spToast = new SpToast(context, 2600, Gravity.BOTTOM);
//        spCustomToast = new SpCustomToast(context);
    }


    public void get_store_list(RequestGetStoreList requestGetStoreList, final IApiResult<GetStoreListResult> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2 = new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2 = serviceGenerator2.createService(ApiService2.class, token);


            Call<GetStoreListResult> call = apiService2.get_store_list(requestGetStoreList);
            call.enqueue(new Callback<GetStoreListResult>() {
                @Override
                public void onResponse(Call<GetStoreListResult> call, Response<GetStoreListResult> response) {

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
                public void onFailure(Call<GetStoreListResult> call, Throwable t) {
                    result.onFailure();
                    //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                }
            });
        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }


    public void get_store_types( final IApiResult<List<KindOfFoodResult>> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2 = new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2 = serviceGenerator2.createService(ApiService2.class, token);


            Call<List<KindOfFoodResult>> call = apiService2.get_store_types();
            call.enqueue(new Callback<List<KindOfFoodResult>>() {
                @Override
                public void onResponse(Call<List<KindOfFoodResult>> call, Response<List<KindOfFoodResult>> response) {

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
                public void onFailure(Call<List<KindOfFoodResult>> call, Throwable t) {
                    result.onFailure();
                    //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                }
            });
        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }



    public void filter_store(RequestFilterStore requestFilterStore, final IApiResult<FilterStoreFilterStoreResult> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2 = new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2 = serviceGenerator2.createService(ApiService2.class, token);


            Call<FilterStoreFilterStoreResult> call = apiService2.filter_store(requestFilterStore);
            call.enqueue(new Callback<FilterStoreFilterStoreResult>() {
                @Override
                public void onResponse(Call<FilterStoreFilterStoreResult> call, Response<FilterStoreFilterStoreResult> response) {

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
                public void onFailure(Call<FilterStoreFilterStoreResult> call, Throwable t) {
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
