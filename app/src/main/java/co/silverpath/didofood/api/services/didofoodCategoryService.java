package co.silverpath.didofood.api.services;

import android.content.Context;
import android.util.Log;

import java.util.List;

import co.silverpath.didofood.api.ApiService2;
import co.silverpath.didofood.api.ServiceGenerator2;
import co.silverpath.didofood.api.models.UpdateCustomerProfileRequest;
import co.silverpath.didofood.api.models.request.AddCustomerAddressRequest;
import co.silverpath.didofood.api.models.request.AddFavoriteStoreRequest;
import co.silverpath.didofood.api.models.request.IncreaseCustomerCreditRequest;
import co.silverpath.didofood.api.models.request.UpdateCustomerAddressRequest;
import co.silverpath.didofood.api.models.result.GetCustomerAddressesResult;
import co.silverpath.didofood.api.models.result.GetCustomerProfileInfoResult;
import co.silverpath.didofood.api.models.result.IncreaseCustomerCreditResult;
import co.silverpath.didofood.api.models.result.KindOfFood;
import co.silverpath.didofood.utils.SpUtils;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didofoodCategoryService {

    String token = "Bearer CfDJ8DOV52EHDEpAoEtc3-ShTNqlfBH6usxWxUhRW0-wlrD6ffK4tKh34aw87I51kP4QzTmEZbtEXDbyt5KnaN8vDziT8iiebIfrtZDee_-aq8XrsJrH2nnK078VTmnDqQbQo0HeLqJjdJ3gpHZmvVpPd2etTSQU2cvJXXzGSYOOcH-9VzZTFka9cK_TTvsaL3Ahfir2iAopZijwbHNZ4MQwMlqO2LQYsaRoKx9i7VHcbfkUiUGhSs_1DZSsBg6D1OJrkpqQ5gm6U5wQYFlKEoeaBtwWbI7HJ51pfZWGbrFDd965Pt8MfFsGTK7HmlK4ZDYZI-mcGNMH02VMS_RNALSvJWKOoIuH9DftrOJU2t6ZkLmRz_vVz35m-uc8mhMuzSVoW31kbWKKVoumEiGgqmdu9ey1kt_wlCxHLKNj9dWmq2VGQ_fSxA1jcLdWJNRiZi7a2kxYmE2ajsjPN0d0B8amCw_uFC0F22sSoLyetpf1oGh-JLOzw3WITj9ALGQkvscG7tuH6n4IbGLf2vGVQNcfjbSmSbLG6sSA7lU6TwTyqLjpAN7hzG67ADNQh_8Rc0V2IvVm82yRe9E9wNiJLBNFskcvZoJXcDNWAwZqpUkNsEPMQ51elVvh1SDc5vPq2j6LNtvXUo5ihj6rudw3RDgKVGHEADY0OdW2P5C1cDXoaa6cDS7Gt8WwCPLXG7E--gDasw";
    private Context context;


    public didofoodCategoryService(Context context) {
        this.context = context;
//        spToast = new SpToast(context, 2600, Gravity.BOTTOM);
//        spCustomToast = new SpCustomToast(context);
    }

    public void getkindoffood(final IApiResult<List<KindOfFood>> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2 = new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2 = serviceGenerator2.createService(ApiService2.class, token);


            Call<List<KindOfFood>> call = apiService2.get_kindOfFood();
            call.enqueue(new Callback<List<KindOfFood>>() {
                @Override
                public void onResponse(Call<List<KindOfFood>> call, Response<List<KindOfFood>> response) {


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
                public void onFailure(Call<List<KindOfFood>> call, Throwable t) {
                    Log.e("faile","fasss");
                }
            });


        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }


}
