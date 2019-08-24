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


    public didofoodUsersService(Context context) {
        this.context = context;
//        spToast = new SpToast(context, 2600, Gravity.BOTTOM);
//        spCustomToast = new SpCustomToast(context);
    }



    public void insert_user_avatar(InsertUserAvatarRequest insertUserAvatarRequest,final IApiResult<String> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer CfDJ8IbjoqskjD9LhffXBXYl2Me7FvvX1KZ9r0U6gT9Fk5xhIufmBfu8B0PMVTm40pm4WEzzrZv4Nyuse_b1oLFdGDtAjQUPsmpM9IcoLZlKioGLQme5KHOhsuov8SqLrzIHhFDY3mW6ObNsF8CINd1kfyBYtHEemdYBqajVDatLfgZ_hcLBSOfWzFbTZwbiziBdmYHrszIB8oZbMl9WuXe9N_8Sidr_KSIw-PhBrIS5X4HDWUj6T9k3eGclMGWSIUzQq0Gobgg_94ga-QKPfK0njr_U6-ji7k_tqeD3e9LVH1uOpuutJn88wLvFYaCuCvQtQO9qDpqgayRn1Ydg0Hza_C0FZLc9Bp14U-LzU7CrmVZygFAiKUaIZ1YofTcpPBIex8vPLwV4TlvhrH3h7u_esjzbF9-5suHp0DT7qiSchy2CZ8qO1XdIoDgmTbwYXsLBppPpYakXTdaTdsERQwpsn9eiOKQBzJM1XNwcWHwiPo18WGLwaFoJL5cY_VPwgac95JHHLBTzifyu14quBvY14gR8KqpW2JpPGGX5jAzBtXP3xW-9ljrNy0C6O4vj0sSH4QMNaYFKWTO4pmHnJhEP28hOW3-LmrEhSVmOJL2OKRxwXjXYb1fFMBdQmvkxLvOfPhTsqh1GzmOx3aZbwPbeFQaQtiuORoUXZB7fjysrdF1dkp_eKgOylNRcxYNUi2Wccg");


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
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer CfDJ8IbjoqskjD9LhffXBXYl2Me7FvvX1KZ9r0U6gT9Fk5xhIufmBfu8B0PMVTm40pm4WEzzrZv4Nyuse_b1oLFdGDtAjQUPsmpM9IcoLZlKioGLQme5KHOhsuov8SqLrzIHhFDY3mW6ObNsF8CINd1kfyBYtHEemdYBqajVDatLfgZ_hcLBSOfWzFbTZwbiziBdmYHrszIB8oZbMl9WuXe9N_8Sidr_KSIw-PhBrIS5X4HDWUj6T9k3eGclMGWSIUzQq0Gobgg_94ga-QKPfK0njr_U6-ji7k_tqeD3e9LVH1uOpuutJn88wLvFYaCuCvQtQO9qDpqgayRn1Ydg0Hza_C0FZLc9Bp14U-LzU7CrmVZygFAiKUaIZ1YofTcpPBIex8vPLwV4TlvhrH3h7u_esjzbF9-5suHp0DT7qiSchy2CZ8qO1XdIoDgmTbwYXsLBppPpYakXTdaTdsERQwpsn9eiOKQBzJM1XNwcWHwiPo18WGLwaFoJL5cY_VPwgac95JHHLBTzifyu14quBvY14gR8KqpW2JpPGGX5jAzBtXP3xW-9ljrNy0C6O4vj0sSH4QMNaYFKWTO4pmHnJhEP28hOW3-LmrEhSVmOJL2OKRxwXjXYb1fFMBdQmvkxLvOfPhTsqh1GzmOx3aZbwPbeFQaQtiuORoUXZB7fjysrdF1dkp_eKgOylNRcxYNUi2Wccg");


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
