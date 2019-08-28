package co.silverpath.didofood;

import android.app.Application;
import android.content.Context;

import co.silverpath.didofood.utils.ConnectivityReceiver;
import io.github.inflationx.calligraphy3.CalligraphyConfig;
import io.github.inflationx.calligraphy3.CalligraphyInterceptor;
import io.github.inflationx.viewpump.ViewPump;

/**
 * Created by mojtaba on 4/21/2018.
 */




public class App extends Application {

    public static Context context;
    private static App mInstance;
    @Override
    public void onCreate() {
        super.onCreate();

        App.context = getApplicationContext();
        mInstance = this;


        ViewPump.init(ViewPump.builder()
                .addInterceptor(new CalligraphyInterceptor(
                        new CalligraphyConfig.Builder()
                                .setDefaultFontPath("font/Thin.ttf")
                                .setFontAttrId(R.attr.fontPath)
                                .build()))
                .build());

    }

    public static Context getAppContext() {
        return App.context;
    }

    public static synchronized App getInstance() {
        return mInstance;
    }

    public void setConnectivityListener(ConnectivityReceiver.ConnectivityReceiverListener listener) {
        ConnectivityReceiver.connectivityReceiverListener = listener;
    }







}
