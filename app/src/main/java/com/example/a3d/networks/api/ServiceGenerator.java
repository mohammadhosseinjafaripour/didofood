package com.example.a3d.networks.api;

import android.text.TextUtils;

import com.example.a3d.App;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;



public class ServiceGenerator {

    public static final String AppMode = "";
    public static final String BASE_URL_RAW = "http://didofood.silverpathco.ir/";
    public static final String BASE_URL = BASE_URL_RAW + "api/v1/";

    private static Retrofit retrofit = null;

    public static Retrofit getClient(){

        if (retrofit == null){
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }

        return retrofit;
    }

    public static OkHttpClient.Builder httpClient = new OkHttpClient.Builder()
            .readTimeout(40, TimeUnit.SECONDS)
            .connectTimeout(60, TimeUnit.SECONDS)
            .addInterceptor(chain -> {
                Request request = chain.request().newBuilder()
                        .addHeader("User-Agent","spsp-agent")
                        .addHeader("Culture", "fa-IR")
                        .addHeader("DeviceType", "SpUtils.getDeviceType()")
                        .addHeader("AppVer","Pelart"+"*"+ "SpUtils.appVersionName(App.getAppContext())+\"*\"+SpUtils.appVersionCode(App.getAppContext())").build();
                return chain.proceed(request);
            });

    public static <S> S createService(Class<S> serviceClass) {
        Retrofit.Builder builder;
        builder =
                new Retrofit.Builder()
                        .baseUrl(BASE_URL)
                        .addConverterFactory(GsonConverterFactory.create());


        OkHttpClient client = httpClient.build();
        retrofit = builder.client(client).build();
        return retrofit.create(serviceClass);
    }

    public static <S> S createServiceRaw(Class<S> serviceClass) {
        Retrofit.Builder builder;
        builder =
                new Retrofit.Builder()
                        .baseUrl(BASE_URL_RAW)
                        .addConverterFactory(GsonConverterFactory.create());


        OkHttpClient client = httpClient.build();
        retrofit = builder.client(client).build();
        return retrofit.create(serviceClass);
    }

    public static <S> S createServiceRawWithAuth(Class<S> serviceClass, String accessToken) {
        Retrofit.Builder builder;
        builder =
                new Retrofit.Builder()
                        .baseUrl(BASE_URL_RAW)
                        .addConverterFactory(GsonConverterFactory.create());

        if (!TextUtils.isEmpty(accessToken)) {
            AuthenticationInterceptor interceptor = new AuthenticationInterceptor(accessToken);

            if (!httpClient.interceptors().contains(interceptor)) {
                httpClient.addInterceptor(interceptor);

                builder.client(httpClient.build());
                retrofit = builder.build();
            }
        }

        OkHttpClient client = httpClient.build();
        retrofit = builder.client(client).build();
        return retrofit.create(serviceClass);
    }
}
