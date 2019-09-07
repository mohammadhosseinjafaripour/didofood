package co.silverpath.didofood.utils;

import android.content.Context;
import android.graphics.Typeface;

/**
 * Created by android_sp on 9/24/2018.
 */

public class SpFonts {

    Context context;

    public SpFonts(Context context) {
        this.context = context;
    }

    public Typeface Heavy(){
        Typeface customFont = FontCache.getTypeface("font/Heavy.ttf", context);
        return customFont;
    }

}
