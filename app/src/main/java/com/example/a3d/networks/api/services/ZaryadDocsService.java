package com.example.a3d.networks.api.services;

import android.content.Context;
import android.view.Gravity;

import com.example.a3d.networks.api.ApiService2;
import com.example.a3d.networks.api.ServiceGenerator2;


/**
 * Created by newuser1 on 12/8/2018.
 */

public class ZaryadDocsService {

    private Context context;

    /*
    به دلیل نیاز به ZaryadUsersService در سرویس ها و ناتوانی سرویس ها در کست spToast
       از دو عدد  کانستراکتور استفاده می کنیم
    * */
    public ZaryadDocsService(Context context) {
        this.context = context;
//        spToast = new SpToast(context, 2600, Gravity.BOTTOM);
//        spCustomToast = new SpCustomToast(context);
    }


//    //متدی جهت گرفتن گروه سند
//    public void getDocsCategories(final IApiResult<GetDocsCategoriesResult> result) {
//        if (SpUtils.isNetworkAvailable(context)) {
//            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
//
//
//            Call<GetDocsCategoriesResult> call = apiService2.getDocsCategories();
//            call.enqueue(new Callback<GetDocsCategoriesResult>() {
//                @Override
//                public void onResponse(Call<GetDocsCategoriesResult> call, Response<GetDocsCategoriesResult> response) {
//
//                    if (!response.isSuccessful()){
//                        /*spToast.show("خطا در برقراری ارتباط");*/
//                        result.unableToConnection();
//                        return;
//                    }
//
//                    if (response.body().getResultCode()==0) {
//                        result.onResponse(call,response,true);
//                    }else {
//                        result.onResponse(call,response,false);
//                        spToast.show(response.body().getMessage());
//                    }
//
//                }
//
//                @Override
//                public void onFailure(Call<GetDocsCategoriesResult> call, Throwable t) {
//                    result.onFailure();
//                    //spCustomToast.whiteToast("خطا در ارتباط با سرور");
//                }
//            });
//        } else {
//            result.unableToConnection();
//            //spCustomToast.whiteToast("به اینترنت متصل نمی باشید");
//        }
//
//
//    }

}
