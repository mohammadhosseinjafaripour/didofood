package co.silverpath.didofood.api.services;

import android.content.Context;

import co.silverpath.didofood.api.ApiService;
import co.silverpath.didofood.api.ApiService2;
import co.silverpath.didofood.api.ServiceGenerator2;
import co.silverpath.didofood.api.models.request.RequestSendActivation;
import co.silverpath.didofood.api.models.request.RequestsendActivationCode;
import co.silverpath.didofood.api.models.result.GetCustomerProfileInfoResult;
import co.silverpath.didofood.utils.SpUtils;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didofoodCustomerRegisteration {


    String token="Bearer " + "CfDJ8CwmABuyw7xPvItSPdFQDkj0fWJy45-yfUld3sfTYuH76WfvXDqwMN6cPjwKiP07IU98iLwK5RxJEe2l6cP-yEK0RmEK5FWRQFPZyTMDE443hP9nq6wzNCIgH8__ceHh_QVN4eLef7FIF3MQTXIjtWvc8hWXfSwB8JcIB3h7oqiinhrme2ut-sUyJkdSqb1PtyeAvKic5yN7GtpPJUoPg10a0vSubUGSY0663hikpCzBwgwoKUPJ32MZO0Gel_sFPlLIyTWiOUVWkfJMwNhj9J__9Vs7Cw1u5iRehBcppsn6ATHTCJpsgUtkC0qdC9OgDzbPRHYz7q1AnV27RJawQmsArzpZ2YD-LPT4-9HyqEFlfxGoV0L0ah-vDP5SrqjeCk_1nRVrKngUqc1w0_5VXKAKYfvPzRXrneUihNvsoOTlFBRqEUH1Y9HKBAtGdsQCs5j4N1ppqdbWmC1LmyePYABZU49InfGOM975zDSgM5kzCvpIkB640khYeurccsWaleWaobb_KyEnTR-PtGu2GbHqe99ujK-zT77E6YrQ2VlRbWrDJvM39ox_QLo8u4Lowq9-0q5XfvyOnxnw_e9PfmoXYrwqCoFHiCHO-ZaQCowc4_fHYTbcF5jXWaWpURaC2bLN7jXajNpwFUuruKY2lIw3XzCp1HFCctlxM0UGt3Vq7hNE6CcWe-POqfNMV1YWSg";

    private Context context;


    public didofoodCustomerRegisteration(Context context) {
        this.context = context;
//        spToast = new SpToast(context, 2600, Gravity.BOTTOM);
//        spCustomToast = new SpCustomToast(context);
    }


    public void Request_resetPass(RequestSendActivation requestSendActivation,final IApiResult<Void> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService apiService2=serviceGenerator2.createService(ApiService.class,token);


            Call<Void> call = apiService2.Request_resetPass(requestSendActivation);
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
        }
        else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }


    public void send_activation_code(RequestsendActivationCode requestsendActivationCode, final IApiResult<Void> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService apiService2=serviceGenerator2.createService(ApiService.class,token);


            Call<Void> call = apiService2.send_activation_code(requestsendActivationCode);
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
