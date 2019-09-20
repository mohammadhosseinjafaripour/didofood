package co.silverpath.didofood.api.services;

import android.content.Context;
import android.util.Log;

import java.util.List;

import co.silverpath.didofood.api.ApiService2;
import co.silverpath.didofood.api.ServiceGenerator2;
import co.silverpath.didofood.api.models.result.KindOfFood;
import co.silverpath.didofood.api.models.result.NotificationList;
import co.silverpath.didofood.preference.SharedPreference;
import co.silverpath.didofood.utils.SpUtils;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didfoodNotificationService {

    String token = "bearer "+SharedPreference.getInstance().getAccessToken();
//    String token = "bearer CfDJ8E0_p2Qf1_lDjfo5vZT0CTxtT_Mdk7ngdF-UBnudriLbwjxskt3xeJ1uwOlocFcqHtwwLUt_LRz8DLMJ2_QHDN_Ddhbc-QDdfs8gDBH7G2dB4sQyxi4DdDdBbxTcpw5HkM_O-R3hdkwaP5deGy7TumpN0mR7rmfaMws3Sz1kFbvbe5MO9DmOc_n8Mn9B1VKmW8dIpVD6gXv1u4lfyprGXI5ErpVzAdgEY60p4I11dNOfpU9jJBvROl1LMvQG8zGImPzXFI7QHKT55stOPYS55WXP4CerEQk5c1Qrkw2vMLo_HivTeVWILb2B6PE898bk4vFmWkkjrkm0CvlCcqvYrKVfpXzWxdaHn4Z-81vHMk_2gOhviNXrTZEF67lLlHj-NVXGUu_0TO9vRmPZY4p7zsTwB6lJNDPCoQ7C0kffHGU1ITW99CX3y2cDZY3IOa58NWNFTC6F68AeanHWC73dzK6oTQppV0OxNKRUyfM-MS29Rk_MS6syX39ypPz6EVFEx1YQTJyQHwQ-f4peNYHXPmRKsYmrnedjNIcKpke8kfNKaKKuDGq3WwtGNPFDCxFKzPRv8vsPbnJlebD7_TBwGDt6kbRscKx9FJXk-yfTqA1birHSH-1n30S1618Hcfc4bxlQkOyMo_KnmBfOUdBfRXQ4kT0AsX5XIfKFQJVvEj3PTj0NtivsK6R7sfKHAp5yzw";
    private Context context;


    public didfoodNotificationService(Context context) {
        this.context = context;
//        spToast = new SpToast(context, 2600, Gravity.BOTTOM);
//        spCustomToast = new SpCustomToast(context);
    }

    public void getNotification(final IApiResult<NotificationList> result,int page_number,int page_size) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2 = new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2 = serviceGenerator2.createService(ApiService2.class, token);


            Call<NotificationList> call = apiService2.getNotification(page_number,page_size);
            call.enqueue(new Callback<NotificationList>() {
                @Override
                public void onResponse(Call<NotificationList> call, Response<NotificationList> response) {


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
                public void onFailure(Call<NotificationList> call, Throwable t) {
                    Log.e("faile","fasss");
                }
            });


        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }

    public void getNotificationCount(final IApiResult<String> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2 = new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2 = serviceGenerator2.createService(ApiService2.class, token);


            Call<String> call = apiService2.getNotificationCount();
            call.enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {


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
                public void onFailure(Call<String> call, Throwable t) {
                    Log.e("faile","fasss");
                }
            });


        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }



}
