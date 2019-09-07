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
    String token = "bearer "+ "CfDJ8NfGOeT8egVBlPA7gyyujqF-UFgsnCiHqLmW7puUuBACdEhFLAeRDWI4rYT4m-CLJPdV84vAYceSAEP6ZER2pN73f9o_nAeAklFkLTiiGozkkKJYbRA-5K5c0Csgx45ooMGW0398Vk5h_DUb4bFbzTUfUk3sPBDJujRmwskBlaTYjLO9s5in9SimSHuCbYn2Yqsm8gmtSP3MUrgfsKZWBuyNbwKhrNeNtI9_aeCP9npZCoZNxdNCOcpk9UwCKor6Ya2BnSJv2PEQlk7Dj5VzYGCySPH1PcBGXzhpPKrozu2niG6w3TIUOr7ANu5r7KwJJAoa_znULwITuZ_f67iLn_8E5lsb8LnrCMSmUNDQxXk5zBtIPJ6NiVwqDsGh2tDEv2P4gHaJnFRuX7lFrg07xY2nUiYdgAn_m8VEOx9br7xgU-TVYw3IHW5qIyf8dPq64YSTOx5XvjjhuANyjW2Z9kXu3gKghFXAtwdP_gkqTCRgcDX66a3xDtY81a7l6WPeF73nOzt-0OXb-VB3TAAaHe3CI435LYBHvGv562m9rwH5RaLW9SDyQNxXzhJeuJPi2BDiOqe3BF67LUbNvbTHxmP9xSpMUic5QS3R7Pdxm8YpvqcENvCdKqI979r_eei6N7-Oza7LuqyrZbilRbE9xvFcUDMb66n4wSghVtmiNYTVfLKzhuM90gfqXkLH9d1TWw";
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
