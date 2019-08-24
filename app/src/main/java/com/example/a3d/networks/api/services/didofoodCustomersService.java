package com.example.a3d.networks.api.services;

import android.content.Context;

import com.example.a3d.networks.api.ApiService2;
import com.example.a3d.networks.api.ServiceGenerator2;
import com.example.a3d.networks.api.models.UpdateCustomerProfileRequest;
import com.example.a3d.networks.api.models.request.AddCustomerAddressRequest;
import com.example.a3d.networks.api.models.request.AddFavoriteStoreRequest;
import com.example.a3d.networks.api.models.request.IncreaseCustomerCreditRequest;
import com.example.a3d.networks.api.models.request.UpdateCustomerAddressRequest;
import com.example.a3d.networks.api.models.result.GetCustomerAddressesResult;
import com.example.a3d.networks.api.models.result.GetCustomerProfileInfoResult;
import com.example.a3d.networks.api.models.result.IncreaseCustomerCreditResult;
import com.example.a3d.utils.SpUtils;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didofoodCustomersService {


    private Context context;


    public didofoodCustomersService(Context context) {
        this.context = context;
//        spToast = new SpToast(context, 2600, Gravity.BOTTOM);
//        spCustomToast = new SpCustomToast(context);
    }


        public void get_customer_profile_info(final IApiResult<GetCustomerProfileInfoResult> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer CfDJ8IbjoqskjD9LhffXBXYl2Me7FvvX1KZ9r0U6gT9Fk5xhIufmBfu8B0PMVTm40pm4WEzzrZv4Nyuse_b1oLFdGDtAjQUPsmpM9IcoLZlKioGLQme5KHOhsuov8SqLrzIHhFDY3mW6ObNsF8CINd1kfyBYtHEemdYBqajVDatLfgZ_hcLBSOfWzFbTZwbiziBdmYHrszIB8oZbMl9WuXe9N_8Sidr_KSIw-PhBrIS5X4HDWUj6T9k3eGclMGWSIUzQq0Gobgg_94ga-QKPfK0njr_U6-ji7k_tqeD3e9LVH1uOpuutJn88wLvFYaCuCvQtQO9qDpqgayRn1Ydg0Hza_C0FZLc9Bp14U-LzU7CrmVZygFAiKUaIZ1YofTcpPBIex8vPLwV4TlvhrH3h7u_esjzbF9-5suHp0DT7qiSchy2CZ8qO1XdIoDgmTbwYXsLBppPpYakXTdaTdsERQwpsn9eiOKQBzJM1XNwcWHwiPo18WGLwaFoJL5cY_VPwgac95JHHLBTzifyu14quBvY14gR8KqpW2JpPGGX5jAzBtXP3xW-9ljrNy0C6O4vj0sSH4QMNaYFKWTO4pmHnJhEP28hOW3-LmrEhSVmOJL2OKRxwXjXYb1fFMBdQmvkxLvOfPhTsqh1GzmOx3aZbwPbeFQaQtiuORoUXZB7fjysrdF1dkp_eKgOylNRcxYNUi2Wccg");


            Call<GetCustomerProfileInfoResult> call = apiService2.get_customer_profile_info();
            call.enqueue(new Callback<GetCustomerProfileInfoResult>() {
                @Override
                public void onResponse(Call<GetCustomerProfileInfoResult> call, Response<GetCustomerProfileInfoResult> response) {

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
                public void onFailure(Call<GetCustomerProfileInfoResult> call, Throwable t) {
                    result.onFailure();
                    //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                }
            });
        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }




    public void update_customer_profile(UpdateCustomerProfileRequest updateCustomerProfileRequest, final IApiResult<String> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer CfDJ8IbjoqskjD9LhffXBXYl2Me7FvvX1KZ9r0U6gT9Fk5xhIufmBfu8B0PMVTm40pm4WEzzrZv4Nyuse_b1oLFdGDtAjQUPsmpM9IcoLZlKioGLQme5KHOhsuov8SqLrzIHhFDY3mW6ObNsF8CINd1kfyBYtHEemdYBqajVDatLfgZ_hcLBSOfWzFbTZwbiziBdmYHrszIB8oZbMl9WuXe9N_8Sidr_KSIw-PhBrIS5X4HDWUj6T9k3eGclMGWSIUzQq0Gobgg_94ga-QKPfK0njr_U6-ji7k_tqeD3e9LVH1uOpuutJn88wLvFYaCuCvQtQO9qDpqgayRn1Ydg0Hza_C0FZLc9Bp14U-LzU7CrmVZygFAiKUaIZ1YofTcpPBIex8vPLwV4TlvhrH3h7u_esjzbF9-5suHp0DT7qiSchy2CZ8qO1XdIoDgmTbwYXsLBppPpYakXTdaTdsERQwpsn9eiOKQBzJM1XNwcWHwiPo18WGLwaFoJL5cY_VPwgac95JHHLBTzifyu14quBvY14gR8KqpW2JpPGGX5jAzBtXP3xW-9ljrNy0C6O4vj0sSH4QMNaYFKWTO4pmHnJhEP28hOW3-LmrEhSVmOJL2OKRxwXjXYb1fFMBdQmvkxLvOfPhTsqh1GzmOx3aZbwPbeFQaQtiuORoUXZB7fjysrdF1dkp_eKgOylNRcxYNUi2Wccg");


            Call<String> call = apiService2.update_customer_profile(updateCustomerProfileRequest);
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



    public void increase_customer_credit(IncreaseCustomerCreditRequest increaseCustomerCreditRequest, final IApiResult<IncreaseCustomerCreditResult> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer CfDJ8IbjoqskjD9LhffXBXYl2Me7FvvX1KZ9r0U6gT9Fk5xhIufmBfu8B0PMVTm40pm4WEzzrZv4Nyuse_b1oLFdGDtAjQUPsmpM9IcoLZlKioGLQme5KHOhsuov8SqLrzIHhFDY3mW6ObNsF8CINd1kfyBYtHEemdYBqajVDatLfgZ_hcLBSOfWzFbTZwbiziBdmYHrszIB8oZbMl9WuXe9N_8Sidr_KSIw-PhBrIS5X4HDWUj6T9k3eGclMGWSIUzQq0Gobgg_94ga-QKPfK0njr_U6-ji7k_tqeD3e9LVH1uOpuutJn88wLvFYaCuCvQtQO9qDpqgayRn1Ydg0Hza_C0FZLc9Bp14U-LzU7CrmVZygFAiKUaIZ1YofTcpPBIex8vPLwV4TlvhrH3h7u_esjzbF9-5suHp0DT7qiSchy2CZ8qO1XdIoDgmTbwYXsLBppPpYakXTdaTdsERQwpsn9eiOKQBzJM1XNwcWHwiPo18WGLwaFoJL5cY_VPwgac95JHHLBTzifyu14quBvY14gR8KqpW2JpPGGX5jAzBtXP3xW-9ljrNy0C6O4vj0sSH4QMNaYFKWTO4pmHnJhEP28hOW3-LmrEhSVmOJL2OKRxwXjXYb1fFMBdQmvkxLvOfPhTsqh1GzmOx3aZbwPbeFQaQtiuORoUXZB7fjysrdF1dkp_eKgOylNRcxYNUi2Wccg");


            Call<IncreaseCustomerCreditResult> call = apiService2.increase_customer_credit(increaseCustomerCreditRequest);
            call.enqueue(new Callback<IncreaseCustomerCreditResult>() {
                @Override
                public void onResponse(Call<IncreaseCustomerCreditResult> call, Response<IncreaseCustomerCreditResult> response) {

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
                public void onFailure(Call<IncreaseCustomerCreditResult> call, Throwable t) {
                    result.onFailure();
                    //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                }
            });
        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }





    public void add_customer_address(AddCustomerAddressRequest addCustomerAddressRequest, final IApiResult<String> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer CfDJ8IbjoqskjD9LhffXBXYl2Me7FvvX1KZ9r0U6gT9Fk5xhIufmBfu8B0PMVTm40pm4WEzzrZv4Nyuse_b1oLFdGDtAjQUPsmpM9IcoLZlKioGLQme5KHOhsuov8SqLrzIHhFDY3mW6ObNsF8CINd1kfyBYtHEemdYBqajVDatLfgZ_hcLBSOfWzFbTZwbiziBdmYHrszIB8oZbMl9WuXe9N_8Sidr_KSIw-PhBrIS5X4HDWUj6T9k3eGclMGWSIUzQq0Gobgg_94ga-QKPfK0njr_U6-ji7k_tqeD3e9LVH1uOpuutJn88wLvFYaCuCvQtQO9qDpqgayRn1Ydg0Hza_C0FZLc9Bp14U-LzU7CrmVZygFAiKUaIZ1YofTcpPBIex8vPLwV4TlvhrH3h7u_esjzbF9-5suHp0DT7qiSchy2CZ8qO1XdIoDgmTbwYXsLBppPpYakXTdaTdsERQwpsn9eiOKQBzJM1XNwcWHwiPo18WGLwaFoJL5cY_VPwgac95JHHLBTzifyu14quBvY14gR8KqpW2JpPGGX5jAzBtXP3xW-9ljrNy0C6O4vj0sSH4QMNaYFKWTO4pmHnJhEP28hOW3-LmrEhSVmOJL2OKRxwXjXYb1fFMBdQmvkxLvOfPhTsqh1GzmOx3aZbwPbeFQaQtiuORoUXZB7fjysrdF1dkp_eKgOylNRcxYNUi2Wccg");


            Call<String> call = apiService2.add_customer_address(addCustomerAddressRequest);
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






    public void get_favorite_stores( final IApiResult<String> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer CfDJ8IbjoqskjD9LhffXBXYl2Me7FvvX1KZ9r0U6gT9Fk5xhIufmBfu8B0PMVTm40pm4WEzzrZv4Nyuse_b1oLFdGDtAjQUPsmpM9IcoLZlKioGLQme5KHOhsuov8SqLrzIHhFDY3mW6ObNsF8CINd1kfyBYtHEemdYBqajVDatLfgZ_hcLBSOfWzFbTZwbiziBdmYHrszIB8oZbMl9WuXe9N_8Sidr_KSIw-PhBrIS5X4HDWUj6T9k3eGclMGWSIUzQq0Gobgg_94ga-QKPfK0njr_U6-ji7k_tqeD3e9LVH1uOpuutJn88wLvFYaCuCvQtQO9qDpqgayRn1Ydg0Hza_C0FZLc9Bp14U-LzU7CrmVZygFAiKUaIZ1YofTcpPBIex8vPLwV4TlvhrH3h7u_esjzbF9-5suHp0DT7qiSchy2CZ8qO1XdIoDgmTbwYXsLBppPpYakXTdaTdsERQwpsn9eiOKQBzJM1XNwcWHwiPo18WGLwaFoJL5cY_VPwgac95JHHLBTzifyu14quBvY14gR8KqpW2JpPGGX5jAzBtXP3xW-9ljrNy0C6O4vj0sSH4QMNaYFKWTO4pmHnJhEP28hOW3-LmrEhSVmOJL2OKRxwXjXYb1fFMBdQmvkxLvOfPhTsqh1GzmOx3aZbwPbeFQaQtiuORoUXZB7fjysrdF1dkp_eKgOylNRcxYNUi2Wccg");


            Call<String> call = apiService2.get_favorite_stores();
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



    public void add_favorite_store(AddFavoriteStoreRequest addFavoriteStoreRequest, final IApiResult<String> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer CfDJ8IbjoqskjD9LhffXBXYl2Me7FvvX1KZ9r0U6gT9Fk5xhIufmBfu8B0PMVTm40pm4WEzzrZv4Nyuse_b1oLFdGDtAjQUPsmpM9IcoLZlKioGLQme5KHOhsuov8SqLrzIHhFDY3mW6ObNsF8CINd1kfyBYtHEemdYBqajVDatLfgZ_hcLBSOfWzFbTZwbiziBdmYHrszIB8oZbMl9WuXe9N_8Sidr_KSIw-PhBrIS5X4HDWUj6T9k3eGclMGWSIUzQq0Gobgg_94ga-QKPfK0njr_U6-ji7k_tqeD3e9LVH1uOpuutJn88wLvFYaCuCvQtQO9qDpqgayRn1Ydg0Hza_C0FZLc9Bp14U-LzU7CrmVZygFAiKUaIZ1YofTcpPBIex8vPLwV4TlvhrH3h7u_esjzbF9-5suHp0DT7qiSchy2CZ8qO1XdIoDgmTbwYXsLBppPpYakXTdaTdsERQwpsn9eiOKQBzJM1XNwcWHwiPo18WGLwaFoJL5cY_VPwgac95JHHLBTzifyu14quBvY14gR8KqpW2JpPGGX5jAzBtXP3xW-9ljrNy0C6O4vj0sSH4QMNaYFKWTO4pmHnJhEP28hOW3-LmrEhSVmOJL2OKRxwXjXYb1fFMBdQmvkxLvOfPhTsqh1GzmOx3aZbwPbeFQaQtiuORoUXZB7fjysrdF1dkp_eKgOylNRcxYNUi2Wccg");


            Call<String> call = apiService2.add_favorite_store(addFavoriteStoreRequest);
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




    public void get_customer_addresses( final IApiResult<GetCustomerAddressesResult> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer CfDJ8IbjoqskjD9LhffXBXYl2Me7FvvX1KZ9r0U6gT9Fk5xhIufmBfu8B0PMVTm40pm4WEzzrZv4Nyuse_b1oLFdGDtAjQUPsmpM9IcoLZlKioGLQme5KHOhsuov8SqLrzIHhFDY3mW6ObNsF8CINd1kfyBYtHEemdYBqajVDatLfgZ_hcLBSOfWzFbTZwbiziBdmYHrszIB8oZbMl9WuXe9N_8Sidr_KSIw-PhBrIS5X4HDWUj6T9k3eGclMGWSIUzQq0Gobgg_94ga-QKPfK0njr_U6-ji7k_tqeD3e9LVH1uOpuutJn88wLvFYaCuCvQtQO9qDpqgayRn1Ydg0Hza_C0FZLc9Bp14U-LzU7CrmVZygFAiKUaIZ1YofTcpPBIex8vPLwV4TlvhrH3h7u_esjzbF9-5suHp0DT7qiSchy2CZ8qO1XdIoDgmTbwYXsLBppPpYakXTdaTdsERQwpsn9eiOKQBzJM1XNwcWHwiPo18WGLwaFoJL5cY_VPwgac95JHHLBTzifyu14quBvY14gR8KqpW2JpPGGX5jAzBtXP3xW-9ljrNy0C6O4vj0sSH4QMNaYFKWTO4pmHnJhEP28hOW3-LmrEhSVmOJL2OKRxwXjXYb1fFMBdQmvkxLvOfPhTsqh1GzmOx3aZbwPbeFQaQtiuORoUXZB7fjysrdF1dkp_eKgOylNRcxYNUi2Wccg");


            Call<GetCustomerAddressesResult> call = apiService2.get_customer_addresses();
            call.enqueue(new Callback<GetCustomerAddressesResult>() {
                @Override
                public void onResponse(Call<GetCustomerAddressesResult> call, Response<GetCustomerAddressesResult> response) {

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
                public void onFailure(Call<GetCustomerAddressesResult> call, Throwable t) {
                    result.onFailure();
                    //spCustomToast.whiteToast("خطا در ارتباط با سرور");
                }
            });
        } else {
            result.unableToConnection();
            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
        }
    }






    public void update_customer_address(UpdateCustomerAddressRequest updateCustomerAddressRequest, final IApiResult<String> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer CfDJ8IbjoqskjD9LhffXBXYl2Me7FvvX1KZ9r0U6gT9Fk5xhIufmBfu8B0PMVTm40pm4WEzzrZv4Nyuse_b1oLFdGDtAjQUPsmpM9IcoLZlKioGLQme5KHOhsuov8SqLrzIHhFDY3mW6ObNsF8CINd1kfyBYtHEemdYBqajVDatLfgZ_hcLBSOfWzFbTZwbiziBdmYHrszIB8oZbMl9WuXe9N_8Sidr_KSIw-PhBrIS5X4HDWUj6T9k3eGclMGWSIUzQq0Gobgg_94ga-QKPfK0njr_U6-ji7k_tqeD3e9LVH1uOpuutJn88wLvFYaCuCvQtQO9qDpqgayRn1Ydg0Hza_C0FZLc9Bp14U-LzU7CrmVZygFAiKUaIZ1YofTcpPBIex8vPLwV4TlvhrH3h7u_esjzbF9-5suHp0DT7qiSchy2CZ8qO1XdIoDgmTbwYXsLBppPpYakXTdaTdsERQwpsn9eiOKQBzJM1XNwcWHwiPo18WGLwaFoJL5cY_VPwgac95JHHLBTzifyu14quBvY14gR8KqpW2JpPGGX5jAzBtXP3xW-9ljrNy0C6O4vj0sSH4QMNaYFKWTO4pmHnJhEP28hOW3-LmrEhSVmOJL2OKRxwXjXYb1fFMBdQmvkxLvOfPhTsqh1GzmOx3aZbwPbeFQaQtiuORoUXZB7fjysrdF1dkp_eKgOylNRcxYNUi2Wccg");


            Call<String> call = apiService2.update_customer_address(updateCustomerAddressRequest);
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
