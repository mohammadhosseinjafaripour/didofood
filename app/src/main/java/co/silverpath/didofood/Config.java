package co.silverpath.didofood;

import android.widget.ImageView;

import androidx.recyclerview.widget.RecyclerView;

public class Config {
    public static Boolean run_once = false;
    public static RecyclerView side = null;
    public static int row_index = 0;
    public static ImageView[] img = null;

    public static final String KEY_AR_DOWNLOAD_STATUS = "ar_download_status";
    public static final String KEY_AR_EXIST = "ar_exist";
}
