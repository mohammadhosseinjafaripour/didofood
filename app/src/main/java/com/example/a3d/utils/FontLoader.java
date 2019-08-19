package com.example.a3d.utils;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

public class FontLoader {

    public static void setFont(final View v, Context mContext, String fontName) {
        if (v instanceof ViewGroup) {
            ViewGroup vg = (ViewGroup) v;
            for (int i = 0; i < vg.getChildCount(); i++) {
                View child = vg.getChildAt(i);
                setFont(child, mContext, "font/" + fontName+".ttf");
            }
        } else if (v instanceof CheckBox) {
            if (((CheckBox) v).getTypeface() != null) {
                ((CheckBox) v).setTypeface(Typeface.createFromAsset(mContext.getAssets(), fontName));

            }
        } else if (v instanceof RadioButton) {
            if (((RadioButton) v).getTypeface() != null) {
                ((RadioButton) v).setTypeface(Typeface.createFromAsset(mContext.getAssets(), fontName));
            }
        } else if (v instanceof EditText) {
            if (((EditText) v).getTypeface() != null) {
                ((EditText) v).setTypeface(Typeface.createFromAsset(mContext.getAssets(), fontName));
            }
        } else if (v instanceof Button) {
            if (((Button) v).getTypeface() != null) {
                ((Button) v).setTypeface(Typeface.createFromAsset(mContext.getAssets(), fontName));

            }
        } else if (v instanceof TextView) {
            if (((TextView) v).getTypeface() != null) {
                ((TextView) v).setTypeface(Typeface.createFromAsset(mContext.getAssets(), fontName));

            }
        }
    }


}
