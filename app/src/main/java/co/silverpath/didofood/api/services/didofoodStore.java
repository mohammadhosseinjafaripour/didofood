package co.silverpath.didofood.api.services;

import android.content.Context;

import co.silverpath.didofood.api.ApiService;
import co.silverpath.didofood.api.ApiService2;
import co.silverpath.didofood.api.ServiceGenerator2;
import co.silverpath.didofood.api.models.request.InsertUserAvatarRequest;
import co.silverpath.didofood.api.models.request.RequestGetStoreList;
import co.silverpath.didofood.api.models.result.GetStoreListResult;
import co.silverpath.didofood.utils.SpUtils;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didofoodStore {


    private Context context;
    String token = "bearer  CfDJ8F7lglJ0lNtMuf5DriB4lh2KnU0MwOZWVvjy8HLoj22wZx483tCadTtKt2dPevaOWS3f_etAsRUmxOroBSkpvQYLuqQNWeCLhKgFXb5BaTcaeVVWtLBqhYnP7xO6EiswrI7eIvbuhlGxZqvi3BCvhxljawQKIhiLafuFO1d4GPKl_58M1WX9kDSf__nlG6UbDQGtJL5qqJ48pY8BLDuPydFe65uyRu0nHUzU7zVXLduy6mD1pidg2F59EcuSDf-l6FqrQ1QChnpCQNs3szf3tdR44gze7_tNkO1iO4gVZKBFx0o3ze_j5BjGfncQse9cV5BFAXAKu00SSq3euX0CX_s31K2fcS_Dint1kJ1087MGA___4VVdAKNfk0Z-hqkclDP9nw7Dv6Vl2_k6ULnQlZ_0H6weuXkKoI5WP1rTh8hSLxYPDypCa0WV4l3RDQu0bE1LmQB0GHTgN8wYEh565M1F2OJ0pyFJwAlX6rh6EtSAQz_-ZkGXXeYYQ1rdVenTd3isTf3cvn0rlKVTf-qPxHvBgjfKU9nv-HZ6XT5J029F8zGcpvRyI4yWUJve-KlQoOPrfsJuNNLuufq7LvGlP-Vrg8MVF00XWJ2Zq_WBvQGsryliKtrf4y540J5bqOH3eDZumkbHpNGbLsbn8vgeC44ADGJ8nR81QIQO7imPMcFn2LhR0mzXmEAWkWtxH7Vdqw";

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
}
