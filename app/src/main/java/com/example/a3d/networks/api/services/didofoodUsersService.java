package com.example.a3d.networks.api.services;

import android.content.Context;

import com.example.a3d.networks.api.ApiService2;
import com.example.a3d.networks.api.ServiceGenerator2;
import com.example.a3d.networks.api.models.request.InsertUserAvatarRequest;
import com.example.a3d.networks.api.models.result.GetCustomerProfileInfoResult;
import com.example.a3d.utils.SpUtils;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didofoodUsersService {

    private Context context;
    String token = "Bearer CfDJ8PTZdhlYwgJCmisHk61WZI1J9If6BlfOshaKPt2l_jyhtGNriTR0Y1PAE1PZL-UDUf3PSyid9SkPlCSy3_DXJgwmhIs3-A5WhPoHjSj1yyQ9QyRy1gqAprxmUfVO-qYfswTTR8s0evtcvNorZKjWomnknxC0SOq_Hap6SmRypgvynlwVegeq8M2pL5RkCIeSDrbc9SRsyoVhlHW9H0Eq-_sGT46DgsAQlHPamfj-Ys4Um-i9U7jGeDTnGy_U2FzhNKBM2fKHtSPwEuQTNANja9MRhxMESMOvKhl6ggKmeztlttsYzI-QQt4NE7H4NvzjMgEw6GPGN8AcSNdUyi6Pn8AiTnGzmGPQsonW38yQTKIPQ-ble-OTFjOUgyNFwKW9owpPbPakDWOoJVBxq7eau_lOrohHIWGa8WiUD8lKk4s_5-JEGTAIsKyf5kU6PBrupt3RUE5d8WlC_g4CGpTH1N6w-FZK5yqEaezqRR732z2iZZQZy5ijMhhaZEOlu2xR5ORkvkM-eSXsHYtCvDFLi9zfL_R-FJ6lcsB63acGUFcs8ltoYLSKWEq8MKUXymgeFPQzZktHrJYZg727BrQ3Qt6L28cFWK5OcBrOm59TVLp9gHiKcg_DEzSZZaIx6oP3bo2J1O7CpItdF8_4GPbTfmj8WkLuYpkBGp1t-bNGm86U5rD5IGmzIQzWUXdH6X3KUg";


    public didofoodUsersService(Context context) {
        this.context = context;
//        spToast = new SpToast(context, 2600, Gravity.BOTTOM);
//        spCustomToast = new SpCustomToast(context);
    }



    public void insert_user_avatar(InsertUserAvatarRequest insertUserAvatarRequest,final IApiResult<String> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


            Call<String> call = apiService2.insert_user_avatar(insertUserAvatarRequest);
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



    public void delete_user_avatar(final IApiResult<String> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


            Call<String> call = apiService2.delete_user_avatar();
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
