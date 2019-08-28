package co.silverpath.didofood.api.services;

import android.content.Context;
import android.util.Log;

import java.util.List;

import co.silverpath.didofood.api.ApiService2;
import co.silverpath.didofood.api.ServiceGenerator2;
import co.silverpath.didofood.api.models.result.KindOfFood;
import co.silverpath.didofood.api.models.result.NotificationList;
import co.silverpath.didofood.utils.SpUtils;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didfoodNotificationService {

    String token = "bearer CfDJ8F4zdirI9nRPnqMpRpe_okiTHTNaVwE6M1Uld1qRzbblK9pS4UjwYPUCwRa17EB140sN6g4wXMjEyGxKsM5JE0l6TuUtntVsGDjFxQIfyFlL7Z2BLj3nUVCOof2dXU18mT0KAu_rRa5gMJ5JmY9x4uPVIjprpqrMn_uHGXqvpElMwUeNlw6jqlr52SfMFrmvn7IMeePlaVaVtwCsBwPDdtmq4yem4pZuV8QHio08S4oHtfiZnqTgzqAKPez9hSZBAkSHfvEUObK1Nu6AUgIsyxpkODuNRpoQxmSV-dNHQpPMq12P_ad2g_1m2xhOZRwd_qplhWza1Sue-tDTXs1OQDEHRx1mzty9kv-PWMLc4gFKTcQajrdtWQY4O1U5ljbgNHwaQJ5Q6swGLHAMqAF4ZksFXoFMSmxIHcrMnnHzxZb86q16hUVx1ZDEoVtwuiF1xVacrO0-nTNMSf706Ravfs-u6NTXODGXCaslp2v_L9Y4MqDWBejgzo-QI_YiF-3akP3XhmmwYQWoGZjL7E8ad3KjKhDsRvzwRUcOmjriPuoqQpuTJctyMlPqc_7RBGFfVo08yQ_KNgUsasRKLQBX_8BcnIkYL06cuy4DEfZ5sMw2RlzmZdI1lEupO_LDqUHeCrUTNR24eBdMpQ0chswI-SxA3vMBargD6XNS-yz6bDj3sSq4H2ymo1zUS5re58pKYw";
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
