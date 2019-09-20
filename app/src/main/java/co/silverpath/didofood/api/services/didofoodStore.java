package co.silverpath.didofood.api.services;

import android.content.Context;

import java.util.List;

import co.silverpath.didofood.api.ApiService;
import co.silverpath.didofood.api.ApiService2;
import co.silverpath.didofood.api.ServiceGenerator2;
import co.silverpath.didofood.api.models.request.FilterStoreFilterStoreResult;
import co.silverpath.didofood.api.models.request.GetStoreDetail;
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
    String token = "bearer CfDJ8E0_p2Qf1_lDjfo5vZT0CTxtT_Mdk7ngdF-UBnudriLbwjxskt3xeJ1uwOlocFcqHtwwLUt_LRz8DLMJ2_QHDN_Ddhbc-QDdfs8gDBH7G2dB4sQyxi4DdDdBbxTcpw5HkM_O-R3hdkwaP5deGy7TumpN0mR7rmfaMws3Sz1kFbvbe5MO9DmOc_n8Mn9B1VKmW8dIpVD6gXv1u4lfyprGXI5ErpVzAdgEY60p4I11dNOfpU9jJBvROl1LMvQG8zGImPzXFI7QHKT55stOPYS55WXP4CerEQk5c1Qrkw2vMLo_HivTeVWILb2B6PE898bk4vFmWkkjrkm0CvlCcqvYrKVfpXzWxdaHn4Z-81vHMk_2gOhviNXrTZEF67lLlHj-NVXGUu_0TO9vRmPZY4p7zsTwB6lJNDPCoQ7C0kffHGU1ITW99CX3y2cDZY3IOa58NWNFTC6F68AeanHWC73dzK6oTQppV0OxNKRUyfM-MS29Rk_MS6syX39ypPz6EVFEx1YQTJyQHwQ-f4peNYHXPmRKsYmrnedjNIcKpke8kfNKaKKuDGq3WwtGNPFDCxFKzPRv8vsPbnJlebD7_TBwGDt6kbRscKx9FJXk-yfTqA1birHSH-1n30S1618Hcfc4bxlQkOyMo_KnmBfOUdBfRXQ4kT0AsX5XIfKFQJVvEj3PTj0NtivsK6R7sfKHAp5yzw";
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


    public void get_store_detail(String store_id,final IApiResult<GetStoreDetail> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2 = new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2 = serviceGenerator2.createService(ApiService2.class, token);


            Call<GetStoreDetail> call = apiService2.get_store_detail(store_id);
            call.enqueue(new Callback<GetStoreDetail>() {
                @Override
                public void onResponse(Call<GetStoreDetail> call, Response<GetStoreDetail> response) {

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
                public void onFailure(Call<GetStoreDetail> call, Throwable t) {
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
