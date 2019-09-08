package co.silverpath.didofood.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.ContextCompat;
import co.silverpath.didofood.R;

/**
 * Created by android_sp on 6/24/2018.
 */

public class SpCustomToast {

    private Context context;
    private SpFonts spFonts;

    public SpCustomToast(Context context) {
        this.context = context;
        spFonts=new SpFonts(context);
    }





    public void greenToast(String message) {
        Toast toast = Toast.makeText(context, message, Toast.LENGTH_SHORT);
        View view = toast.getView();
        view.setBackgroundResource(R.drawable.toast_succes_background);
        TextView text = view.findViewById(android.R.id.message);
        text.setTextSize(16);
        text.setTypeface(spFonts.Heavy());
        text.setTextColor(context.getResources().getColor(R.color.colorWhite));
        toast.show();
    }


    public void redToast(String message) {
        Toast toast = Toast.makeText(context, message, Toast.LENGTH_LONG);
        View view = toast.getView();
        view.setBackgroundResource(R.drawable.red_toast_background);
        TextView text = view.findViewById(android.R.id.message);
        text.setTextSize(16);
        text.setTypeface(spFonts.Heavy());
        text.setTextColor(context.getResources().getColor(R.color.colorWhite));
        toast.show();
    }

    public void brownDarkToast(String message) {
        Toast toast = Toast.makeText(context, message, Toast.LENGTH_LONG);
        View view = toast.getView();
        view.setBackgroundResource(R.drawable.brown_toast_background);
        TextView text = view.findViewById(android.R.id.message);
        text.setTextSize(16);
        text.setTypeface(spFonts.Heavy());
        text.setTextColor(context.getResources().getColor(R.color.colorWhite));
        toast.show();
    }


    public void whiteToast(String message) {
        Toast toast = Toast.makeText(context, message, Toast.LENGTH_LONG);
        View view = toast.getView();
        view.setBackgroundResource(R.drawable.white_toast_background);
        TextView text = view.findViewById(android.R.id.message);
        text.setTextSize(16);
        text.setTypeface(spFonts.Heavy());
        text.setTextColor(context.getResources().getColor(R.color.colorBlueDark));
        toast.show();
    }


    public void customToast(String message,int backgroundColor,int messageColor) {
        try {
            Toast toast = new Toast(context);
            toast.setDuration(Toast.LENGTH_LONG);
            toast.setText(message);
            View view = toast.getView();
            view.setBackgroundResource(R.drawable.brown_toast_background);
            TextView text = view.findViewById(android.R.id.message);
            text.setTextSize(16);
            text.setTypeface(spFonts.Heavy());
            text.setTextColor(context.getResources().getColor(messageColor));

            Drawable shape = view.getBackground();
            if (shape instanceof ShapeDrawable) {
                ShapeDrawable shapeDrawable = (ShapeDrawable) shape;
                shapeDrawable.getPaint().setColor(ContextCompat.getColor(context,backgroundColor));
            }

            toast.show();
        }catch (Exception e){}
    }
}
