package co.silverpath.didofood.api.services;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

/**
 * Created by android_sp on 7/29/2018.
 */

public interface IApiResult<T> {
    void onResponse(Call<T> call, Response<T> response,boolean Successfull);
    void onFailure();
    void unableToConnection();
}
