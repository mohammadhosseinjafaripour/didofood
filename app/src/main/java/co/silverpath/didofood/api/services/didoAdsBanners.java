package co.silverpath.didofood.api.services;

import android.content.Context;
import android.util.Log;

import java.util.List;

import co.silverpath.didofood.api.ApiService2;
import co.silverpath.didofood.api.ServiceGenerator2;
import co.silverpath.didofood.api.models.request.RequestgetAdsBannersSlider;
import co.silverpath.didofood.api.models.result.GetAdsBannersSliderResult;
import co.silverpath.didofood.api.models.result.KindOfFood;
import co.silverpath.didofood.preference.SharedPreference;
import co.silverpath.didofood.utils.SpUtils;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didoAdsBanners {
    private Context context;
    String token = "bearer "+ SharedPreference.getInstance().getAccessToken();
    public didoAdsBanners(Context context) {
        this.context = context;
//        spToast = new SpToast(context, 2600, Gravity.BOTTOM);
//        spCustomToast = new SpCustomToast(context);
    }



    public void get_ads_banners(RequestgetAdsBannersSlider requestgetAdsBannersSlider,final IApiResult<List<GetAdsBannersSliderResult>> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2 = new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2 = serviceGenerator2.createService(ApiService2.class, token);


            Call<List<GetAdsBannersSliderResult>> call = apiService2.get_ads_banners(requestgetAdsBannersSlider);
            call.enqueue(new Callback<List<GetAdsBannersSliderResult>>() {
                @Override
                public void onResponse(Call<List<GetAdsBannersSliderResult>> call, Response<List<GetAdsBannersSliderResult>> response) {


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
                public void onFailure(Call<List<GetAdsBannersSliderResult>> call, Throwable t) {
                    Log.e("faile","fasss");
                }
            });


        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }


}
