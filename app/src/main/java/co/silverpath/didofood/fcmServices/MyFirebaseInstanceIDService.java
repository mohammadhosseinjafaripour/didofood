package co.silverpath.didofood.fcmServices;


import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.FirebaseInstanceIdService;

import co.silverpath.didofood.preference.SharedPreference;

/**
 * Created by SilverPath3 on 11/25/2017.
 */

public class MyFirebaseInstanceIDService extends FirebaseInstanceIdService {

    @Override
    public void onTokenRefresh() {

        //GET UPDATED TOKEN
        String refreshedToken = FirebaseInstanceId.getInstance().getToken();

        SharedPreference.getInstance().setRegId(refreshedToken);
    }
}
