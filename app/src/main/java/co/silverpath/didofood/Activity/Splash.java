package co.silverpath.didofood.Activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import co.silverpath.didofood.R;
import co.silverpath.didofood.preference.SharedPreference;

public class Splash extends Activity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        int secondsDelayed = 1;
        SharedPreference.getInstance().setAccessToken("CfDJ8E0_p2Qf1_lDjfo5vZT0CTxtT_Mdk7ngdF-UBnudriLbwjxskt3xeJ1uwOlocFcqHtwwLUt_LRz8DLMJ2_QHDN_Ddhbc-QDdfs8gDBH7G2dB4sQyxi4DdDdBbxTcpw5HkM_O-R3hdkwaP5deGy7TumpN0mR7rmfaMws3Sz1kFbvbe5MO9DmOc_n8Mn9B1VKmW8dIpVD6gXv1u4lfyprGXI5ErpVzAdgEY60p4I11dNOfpU9jJBvROl1LMvQG8zGImPzXFI7QHKT55stOPYS55WXP4CerEQk5c1Qrkw2vMLo_HivTeVWILb2B6PE898bk4vFmWkkjrkm0CvlCcqvYrKVfpXzWxdaHn4Z-81vHMk_2gOhviNXrTZEF67lLlHj-NVXGUu_0TO9vRmPZY4p7zsTwB6lJNDPCoQ7C0kffHGU1ITW99CX3y2cDZY3IOa58NWNFTC6F68AeanHWC73dzK6oTQppV0OxNKRUyfM-MS29Rk_MS6syX39ypPz6EVFEx1YQTJyQHwQ-f4peNYHXPmRKsYmrnedjNIcKpke8kfNKaKKuDGq3WwtGNPFDCxFKzPRv8vsPbnJlebD7_TBwGDt6kbRscKx9FJXk-yfTqA1birHSH-1n30S1618Hcfc4bxlQkOyMo_KnmBfOUdBfRXQ4kT0AsX5XIfKFQJVvEj3PTj0NtivsK6R7sfKHAp5yzw");
        new Handler().postDelayed(() -> {
            if (SharedPreference.getInstance().getIsLogin()) {
                startActivity(new Intent(Splash.this, co.silverpath.didofood.MainActivity.class));
                finish();
            } else {
                // TODO: 9/7/2019  should be LoginPage  :D
                startActivity(new Intent(Splash.this, co.silverpath.didofood.MainActivity.class));
                finish();
            }

        }, secondsDelayed * 5000);
    }
}