package co.silverpath.didofood.preference;


public class SharedPreference {

    private SharedPreferenceHelper preferenceHelper;
    private static SharedPreference instance = new SharedPreference();
    public static SharedPreference getInstance() {
        return instance;
    }
    private SharedPreference() {
        preferenceHelper = new SharedPreferenceHelper();
    }



    public void setIsLogin(Boolean isLogin) {
        preferenceHelper.setBoolean("isLogin", isLogin);
    }

    public Boolean getIsLogin() {
        return preferenceHelper.getBoolean("isLogin", false);
    }

    public void setAccessToken(String accessToken) {
        preferenceHelper.setString("accessToken", accessToken);
    }

    public String getAccessToken() {
        return preferenceHelper.getString("accessToken", "");
    }

    public void setRefreshToken(String refreshToken) {
        preferenceHelper.setString("refreshToken", refreshToken);
    }

    public String getRefreshToken() {
        return preferenceHelper.getString("refreshToken", "");
    }

    public void setFullName(String FullName) {
        preferenceHelper.setString("FullName", FullName);
    }

    public String getFullName() {
        return preferenceHelper.getString("FullName", "");
    }


    public void setImageUrl(String ImageUrl) {
        preferenceHelper.setString("ImageUrl", ImageUrl);
    }

    public String getImageUrl() {
        return preferenceHelper.getString("ImageUrl", "");
    }

    public void setMobile(String phoneNumber) {
        preferenceHelper.setString("mobile", phoneNumber);
    }

    public String getMobile() {
        return preferenceHelper.getString("mobile", "");
    }

    public void setPhoneNumber(String phoneNumber) {
        preferenceHelper.setString("phone", phoneNumber);
    }

    public String getPhoneNumber() {
        return preferenceHelper.getString("phone", "");
    }


    public void setEmail(String email) {
        preferenceHelper.setString("email", email);
    }

    public String getEmail() {
        return preferenceHelper.getString("email", "");
    }


    public void setCredit(String credit) {
        preferenceHelper.setString("Credit", credit);
    }

    public String getCredit() {
        return preferenceHelper.getString("Credit", "");
    }


    public void setUserCode(String UserCode) {
        preferenceHelper.setString("UserCode", UserCode);
    }

    public String getUserCode() {
        return preferenceHelper.getString("UserCode", "");
    }


    public void setFirstName(String firstName) {
        preferenceHelper.setString("firstName", firstName);
    }

    public String getFirsName() {
        return preferenceHelper.getString("firstName", "");
    }


    public void setLasttName(String lasttName) {
        preferenceHelper.setString("lastname", lasttName);
    }

    public String getLastName() {
        return preferenceHelper.getString("lastname", "");
    }


    public void setTelegramLink(String telegramLink) {
        preferenceHelper.setString("telegramLink", telegramLink);
    }

    public String getTelegramLink() {
        return preferenceHelper.getString("telegramLink", "");
    }


    public void setInstaLink(String instaLink) {
        preferenceHelper.setString("instaLink", instaLink);
    }

    public String getinstaLink() {
        return preferenceHelper.getString("instaLink", "");
    }


    public void setRegId(String regId){
        preferenceHelper.setString("regId" , regId);
    }

    public String getRegId(){
        return preferenceHelper.getString("regId" , "");
    }


}