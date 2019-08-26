package co.silverpath.didofood.api;

import co.silverpath.didofood.api.models.request.RequestSendActivation;
import co.silverpath.didofood.api.models.request.RequestsendActivationCode;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {



    ///برای ورود و فرستادن sms

    @POST("CustomersRegistrations/send_activation_code")
    Call<Void> Request_resetPass(@Body RequestSendActivation requestSendActivation);


    //برای فرستادن کد تایید
    @POST("CustomersRegistrations/send_activation_code")
    Call<Void> send_activation_code(@Body RequestsendActivationCode requestsendActivationCode);


//
//    //محاسبه قیمت زمان های انتخاب شده
//    @POST("pelato/Reservations/CalculteTimingsPrice")
//    Call<CalculateTimingPrice_Result>CalculteTimingsPrice(@Body CalculteTimingsPrice_Request calculteTimingsPrice_request);
//
//
//    //ورود
//    @FormUrlEncoded
//    @POST("Token")
//    Call<LoginResults> userLogin(@Field("grant_type") String grant_type, @Field("username") String u, @Field("password") String p);
//
//
//
//    //چک کردن ورژن جدید برنامه
//    @POST("pelato/Misc/CheckAppVersion")
//    Call<Check_version_result> CheckAppVersion(@Body Check_version_request check_version_request);

}
