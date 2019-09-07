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