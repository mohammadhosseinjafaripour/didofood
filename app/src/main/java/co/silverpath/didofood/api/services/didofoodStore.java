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
import co.silverpath.didofood.preference.SharedPreference;
import co.silverpath.didofood.utils.SpUtils;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didofoodStore {


    private Context context;
    String token = "bearer "+ "CfDJ8NAy-byZrwtDq1PynHIUclx70kPkSKxLw3Cjp310pL3baHKeze2bxkvR_8IH3Nlwkw5fospqPgi8SZvpYHunzT7JDxJ5W-efy1yGPq5jqTKo8NpMSRVo8B4zGB8GziNC2_FvbS3Scjsn8DXpZg3bzf6-QbAefc3mTEGvwkQEWEmOcn_XNiVLnA4hAEYIGQtlI8keqgXGdOGDdJz1uIeTMg8uf3aLKtMTZRbHg4njrbuIdjGhvWJej-tA46v7gD7DodotyBjMIv9cO-kiYKpFTa8bBj4stCcqTyNGcUhPXw4C5_ZuPZ1mJ38o7YteLOnhdDEoEEiZcG7ygkWY6HF8YYaRFLvZ4HDnbhnlNe0vW25eRUnMYRQEPuwyrLrlyTCEQeQWNX8giso3Bqrlt5XRcpUzte-ekPS_rJZtdnRt6AQ0yxNU02D7EyBjbvRQ_NlutLt5AQqF0VS_raZobt2hb9AUqguSBbDDrpn85w8dlzkkPaP9WDBPSTj5siGQCHGM6cT1lfM8iYCDvajoGJVnptdDOm2_gS2dKd2DuBOWQ4Bp7STAiWE5eyBO6zEcwjSNOHLOvV00JKxqzmgeaYjd4ik_-KlII7TerUYzDR9GWP3JiY7fT2tR955ArJzSC6RbBRLmoYODafWAT2i23lEw-ZX0AuDKqcrs5HjUMvt2oCk5ryV0PYz8rfipI_zJTVLJuA";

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
