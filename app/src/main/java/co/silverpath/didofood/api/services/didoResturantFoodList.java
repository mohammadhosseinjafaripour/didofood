package co.silverpath.didofood.api.services;

import android.content.Context;

import java.util.List;

import co.silverpath.didofood.api.ApiService2;
import co.silverpath.didofood.api.ServiceGenerator2;
import co.silverpath.didofood.api.models.result.GetStoreListResult;
import co.silverpath.didofood.api.models.result.getStoreServicesList;
import co.silverpath.didofood.preference.SharedPreference;
import co.silverpath.didofood.utils.SpUtils;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didoResturantFoodList {


    private Context context;
//    String token = "bearer " + SharedPreference.getInstance().getAccessToken();
    String token = "bearer CfDJ8MPLHaS25RJHlOFB-0tXhEBXcSzwIwCiG-u-OB54HRTkHrMFSflW9pSmuGi_D-lUuDQ9bqwdTWKOZjrq2M04gBYxQg7-WEDR4wpbrcL4RplMPHYgK9vajqxinnOMNWvawrU4qKNTd0IJilT6cwl2uf7YOiobn3gCpGXI1enfVb302Ifj0LmGoc45exV-Tq5wyPdZlFdYOux3GzNGGfdS0Ogpz73UjgZARW8VLq4p620GAFG3DqoBLYcRu1pxoL_1M_dL5uhUOI6xATdml0d7cwmMdHwGboUzOSyLvA8wWnKycy1V5LL5yHmPbfU-duFjqzqDlzrSchiJCW-i9faOWrdU-LKMjkCAnJaT1LP5ADDTEvFdVRVDmFdGqloJcroLE67cXBJnLH8GjaURQ4rgPR-S3vdRVa2kG9nFrCI0g1eeAzJBIDb4dQHMPGINZNeFoCmnH6vcOi6mAjbr4OKUYdHQb71HBp8TwO2_4c2VRrvYnU8fmSNVzGZ0b_Y9rlEMCYveN7HUq082VpCpaIZPcO7CTtGin9pBdQvZ08A9OMw7ssXuPSVJY9s6eHUxD-b6p6pwlINGXPcTHFjeRtLWHH25NpEJ2RpJ63s3xV-R4BshC2YIqXTAfoie-p0M99Z1hFrZhUfxV3-gIRsNJeKH1mMzDO3ZQcO_bKqQgtx9fWSaTBUq3mAsaQ4pDwhNOmT_-w";

    public didoResturantFoodList(Context context) {
        this.context = context;
//        spToast = new SpToast(context, 2600, Gravity.BOTTOM);
//        spCustomToast = new SpCustomToast(context);
    }


    public void get_services_list(final IApiResult<List<getStoreServicesList>> result, String store_id) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2 = new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2 = serviceGenerator2.createService(ApiService2.class, token);


            Call<List<getStoreServicesList>> call = apiService2.get_store_services(store_id);
            call.enqueue(new Callback<List<getStoreServicesList>>() {
                @Override
                public void onResponse(Call<List<getStoreServicesList>> call, Response<List<getStoreServicesList>> response) {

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
                public void onFailure(Call<List<getStoreServicesList>> call, Throwable t) {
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
