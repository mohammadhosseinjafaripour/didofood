package co.silverpath.didofood.api.services;

import android.content.Context;

import co.silverpath.didofood.api.ApiService2;
import co.silverpath.didofood.api.ServiceGenerator2;
import co.silverpath.didofood.api.models.request.InsertUserAvatarRequest;
import co.silverpath.didofood.utils.SpUtils;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class didofoodUsersService {

    private Context context;
    String token="Bearer CfDJ8MWL9gQ-MMJIoXa0uVC6jXLtLkdYJz1nzI6vhBCV7z2QLCqyCAp7dztEIRN7nwe5Ig57N-jvtalHr-mQNgsBbz7-bZCZ0hswdN6Pxcz7MzadSmrFRFsU9NSWbPNRdhJC5Tg4Kl-Ed_V2dK4EFaeYVZmFR0H7TcWB9zakb5NDGM8oFqbQ9mNfjjwjDbBTNYWxbbJIYy63xV6LHSLZOO7tuaftjew1mv6vX5HlnJ1yvD4LAlZxzP4id7GuyYmIOcBBVyZMZ8jvQHYhpMzKI2Ulna-GvVNbWw0ubLCfvEL0UQxwSEtUIAQu3RMv2JXAIvDnZJdVPmY2lX2gDYZqJChtEMy1wK0-uXEQONhJB9IzjsGUCBMUiG16sxjbXh0jrhMwE-yVfOPVPrBvVYGuWsSp39PXAh5YcgcaGr9wejyKf6FefmzAKipik4kWTV7Sbb5sD-fEePaHsIX43q0U04NEmJ-x8tBlY8f2AtFptZ_x8NcwczbLuYYB0HZ53IsbfUb5VwLNGI7ghcvPqsw5pcTctuoO2deJTQg8ZiJQ2JlLoBJhIlXc876JIfkpbFoNhjWTr6QLeHaBwGXANr2nLbLoTYEHzz9a7ATnIxxnzTEkq1Sepma_9O-WYRK5t-XMyR_1CLhk64OG1z1GiPDQ7NAxU4s3TeS6BP6kXCW-0sc3DUkY6d1hk09jozhDlux7RwUWuw";


    public didofoodUsersService(Context context) {
        this.context = context;
//        spToast = new SpToast(context, 2600, Gravity.BOTTOM);
//        spCustomToast = new SpCustomToast(context);
    }



    public void insert_user_avatar(InsertUserAvatarRequest insertUserAvatarRequest, final IApiResult<Void> result) {
        if (SpUtils.isNetworkAvailable(context)) {
            ServiceGenerator2 serviceGenerator2=new ServiceGenerator2();
//            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,"Bearer "+ SharedPreference.getInstance().getAccessToken());
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


            Call<Void> call = apiService2.insert_user_avatar(insertUserAvatarRequest);
            call.enqueue(new Callback<Void>() {
                @Override
                public void onResponse(Call<Void> call, Response<Void> response) {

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
                public void onFailure(Call<Void> call, Throwable t) {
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
            ApiService2 apiService2=serviceGenerator2.createService(ApiService2.class,token);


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
