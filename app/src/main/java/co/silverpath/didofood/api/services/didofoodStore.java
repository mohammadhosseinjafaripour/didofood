package co.silverpath.didofood.api.services;

import android.content.Context;

import java.util.List;

import co.silverpath.didofood.api.ApiService;
import co.silverpath.didofood.api.ApiService2;
import co.silverpath.didofood.api.ServiceGenerator2;
import co.silverpath.didofood.api.models.request.InsertUserAvatarRequest;
import co.silverpath.didofood.api.models.request.RequestGetStoreList;
import co.silverpath.didofood.api.models.result.GetStoreListResult;
import co.silverpath.didofood.api.models.result.KindOfFoodResult;
import co.silverpath.didofood.utils.SpUtils;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didofoodStore {


    private Context context;
    String token = "bearer CfDJ8F4zdirI9nRPnqMpRpe_okiTHTNaVwE6M1Uld1qRzbblK9pS4UjwYPUCwRa17EB140sN6g4wXMjEyGxKsM5JE0l6TuUtntVsGDjFxQIfyFlL7Z2BLj3nUVCOof2dXU18mT0KAu_rRa5gMJ5JmY9x4uPVIjprpqrMn_uHGXqvpElMwUeNlw6jqlr52SfMFrmvn7IMeePlaVaVtwCsBwPDdtmq4yem4pZuV8QHio08S4oHtfiZnqTgzqAKPez9hSZBAkSHfvEUObK1Nu6AUgIsyxpkODuNRpoQxmSV-dNHQpPMq12P_ad2g_1m2xhOZRwd_qplhWza1Sue-tDTXs1OQDEHRx1mzty9kv-PWMLc4gFKTcQajrdtWQY4O1U5ljbgNHwaQJ5Q6swGLHAMqAF4ZksFXoFMSmxIHcrMnnHzxZb86q16hUVx1ZDEoVtwuiF1xVacrO0-nTNMSf706Ravfs-u6NTXODGXCaslp2v_L9Y4MqDWBejgzo-QI_YiF-3akP3XhmmwYQWoGZjL7E8ad3KjKhDsRvzwRUcOmjriPuoqQpuTJctyMlPqc_7RBGFfVo08yQ_KNgUsasRKLQBX_8BcnIkYL06cuy4DEfZ5sMw2RlzmZdI1lEupO_LDqUHeCrUTNR24eBdMpQ0chswI-SxA3vMBargD6XNS-yz6bDj3sSq4H2ymo1zUS5re58pKYw";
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

}
