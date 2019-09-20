package co.silverpath.didofood.api;


import java.util.List;

import co.silverpath.didofood.api.models.UpdateCustomerProfileRequest;
import co.silverpath.didofood.api.models.request.AddCustomerAddressRequest;
import co.silverpath.didofood.api.models.request.AddFavoriteStoreRequest;
import co.silverpath.didofood.api.models.request.FilterStoreFilterStoreResult;
import co.silverpath.didofood.api.models.request.GetStoreDetail;
import co.silverpath.didofood.api.models.request.IncreaseCustomerCreditRequest;
import co.silverpath.didofood.api.models.request.InsertUserAvatarRequest;
import co.silverpath.didofood.api.models.request.RemoveFavoriteStoreRequest;
import co.silverpath.didofood.api.models.request.RequestFilterStore;
import co.silverpath.didofood.api.models.request.RequestGetStoreList;
import co.silverpath.didofood.api.models.request.RequestgetAdsBannersSlider;

import co.silverpath.didofood.api.models.request.UpdateCustomerAddressRequest;
import co.silverpath.didofood.api.models.request.deleteUserAvatarRequest;
import co.silverpath.didofood.api.models.result.FavoriteStoresResult;
import co.silverpath.didofood.api.models.result.GetAdsBannersSliderResult;
import co.silverpath.didofood.api.models.result.GetCustomerAddressesResult;
import co.silverpath.didofood.api.models.result.GetCustomerProfileInfoResult;
import co.silverpath.didofood.api.models.result.GetStoreListResult;
import co.silverpath.didofood.api.models.result.IncreaseCustomerCreditResult;
import co.silverpath.didofood.api.models.result.KindOfFood;
import co.silverpath.didofood.api.models.result.NotificationList;
import co.silverpath.didofood.api.models.result.KindOfFoodResult;
import co.silverpath.didofood.api.models.result.NotificationList;
import co.silverpath.didofood.api.models.result.getStoreServicesList;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ApiService2 {


    @GET("Services/get_store_services/{store_id}")
    Call<List<getStoreServicesList>> get_store_services(@Path("store_id") String store_id);

    @GET("stores/get_store_detail/{store_id}")
    Call<GetStoreDetail> get_store_detail(@Path("store_id") String store_id);

    //    //گرفتن اطلاعات کاربر
    @GET("Customers/get_customer_profile_info")
    Call<GetCustomerProfileInfoResult> get_customer_profile_info();

    //گرفتن انواع دسته بندی
    @GET("ServicesCategories/get_services_categories")
    Call<List<KindOfFood>> get_kindOfFood();


    @GET("Notification/get_user_notification/{page_number}/{page_size}")
    Call<NotificationList> getNotification(@Path("page_number") int page_number, @Path("page_size") int page_size);

    @GET("Notification/has_new_notification")
    Call<String> getNotificationCount();


    //    آپدیت اطلاعات کاربر
    @PUT("Customers/update_customer_profile")
    Call<String> update_customer_profile(@Body UpdateCustomerProfileRequest updateCustomerProfileRequest);

    //
    //   اضافه کردن به علاقه مندی
    @POST("Customers/add_favorite_store")
    Call<String> add_favorite_store(@Body AddFavoriteStoreRequest addFavoriteStoreRequest);
//

    //حذف از علاقه مندی
    @POST("Customers/remove_favorite_store")
    Call<Void> remove_favorite_store(@Body RemoveFavoriteStoreRequest removeFavoriteStoreRequest);


    // وضعیت از علاقه مندی
    @GET("Customers/check_favorite_stores/{store_id}")
    Call<String> check_favorite_stores(@Path("store_id") String store_id);


    //*//////
    //گرفتن علاقه مندی ها
    @GET("Customers/get_favorite_stores/{page_number}/{page_size}")
    Call<FavoriteStoresResult> get_favorite_stores(@Path("page_number") int page_number, @Path("page_size") int page_size);



    //    افزایش اعتبار
    @POST("Customers/increase_customer_credit")
    Call<IncreaseCustomerCreditResult> increase_customer_credit(@Body IncreaseCustomerCreditRequest increaseCustomerCreditRequest);

    //    اضافه کردن آدرس
    @POST("Customers/add_customer_address")
    Call<Void> add_customer_address(@Body AddCustomerAddressRequest addCustomerAddressRequest);

    //    گرفتن آدرس
    @GET("Customers/get_customer_addresses")
    Call<List<GetCustomerAddressesResult>> get_customer_addresses();
    //

    //    حذف آدرس
    @DELETE("Customers/delete_customer_address/{id}")
    Call<Void> delete_customer_address(@Path("id") Integer id);

    //    آپدیت آدرس
    @PUT("Customers/update_customer_address")
    Call<Void> update_customer_address(@Body UpdateCustomerAddressRequest updateCustomerAddressRequest);


    //    اضافه کردن عکس
    @POST("Users/insert_user_avatar")
    Call<Void> insert_user_avatar(@Body InsertUserAvatarRequest insertUserAvatarRequest);

    // حذف عکس
    @DELETE("Users/delete_user_avatar")
    Call<String> delete_user_avatar();


    // برای گرفتن لیست  ها
    @POST("Stores/get_store_list")
    Call<GetStoreListResult> get_store_list(@Body RequestGetStoreList requestGetStoreList);


    //گرفتن انواع دسته بندی
    @GET("Stores/get_store_types")
    Call<List<KindOfFoodResult>> get_store_types();


    //گرفتن انواع اسلایدر
    @POST("AdsBanners/get_ads_banners")
    Call<List<GetAdsBannersSliderResult>> get_ads_banners(@Body RequestgetAdsBannersSlider  requestgetAdsBannersSlider);


    //جستجو
    @POST("/api/v1/Stores/filter_store")
    Call<FilterStoreFilterStoreResult> filter_store(@Body RequestFilterStore requestFilterStore );

}
