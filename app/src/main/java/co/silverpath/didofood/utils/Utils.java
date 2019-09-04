package co.silverpath.didofood.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.bumptech.glide.Glide;

import co.silverpath.didofood.R;
import es.dmoral.toasty.Toasty;

public class Utils {


    public boolean checkIfAlreadyhavePermission(Context context, String permission /*Manifest.permission.Type*/) {
        int result = ContextCompat.checkSelfPermission(context, permission);
        if (result == PackageManager.PERMISSION_GRANTED) {
            return true;
        } else {
            return false;
        }
    }

    public void requestForSpecificPermission(Activity context, String[] Permission_Array /*new String[]{Manifest.Type*/) {
        ActivityCompat.requestPermissions(context, Permission_Array, 110);
    }

    public void requestForSpecificPermission(Activity context, String[] Permission_Array /*new String[]{Manifest.Type*/, int code) {
        ActivityCompat.requestPermissions(context, Permission_Array, code);
    }

    public boolean checkBuildVersionPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            return true;
        } else {
            return false;
        }
    }

    public void permissionAlert(Activity context, String title, String msg, int img, Runnable process_permission, Runnable cancel) {
        Handler handler = new Handler();
        Dialog dialog = new Dialog(context);
        dialog.setContentView(R.layout.dialog_permission);
        LinearLayout background_color = dialog.findViewById(R.id.background_color);
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.dialog_bg_white);

        dialog.setCancelable(false);
        int width = (int) (context.getResources().getDisplayMetrics().widthPixels * 0.90);
        Window window = dialog.getWindow();
        window.setLayout(width, LinearLayout.LayoutParams.WRAP_CONTENT);


        TextView access = dialog.findViewById(R.id.access);
        TextView denied = dialog.findViewById(R.id.denied);
        TextView title_tv = dialog.findViewById(R.id.title);
        TextView sub_title = dialog.findViewById(R.id.sub_title);
        ImageView img_view = dialog.findViewById(R.id.img);

        title_tv.setText(title);
        sub_title.setText(msg);
        Glide.with(context).asBitmap().load(img).into(img_view);

        access.setOnClickListener(v -> {
            handler.post(process_permission);
            dialog.dismiss();
        });
        denied.setOnClickListener(v -> {
            handler.post(cancel);
            dialog.dismiss();
        });

        dialog.show();


    }


    public void payResultAlert(Activity context, Boolean pay_result, @Nullable Runnable task_to_do) {
        Dialog dialog = new Dialog(context, R.style.Custom_Dialog);
        dialog.setContentView(R.layout.dialog_pay_resulty);

        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setGravity(Gravity.BOTTOM);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        dialog.getWindow().getAttributes().windowAnimations = R.style.PauseDialogAnimation;

        TextView title_tv = dialog.findViewById(R.id.title);
        Button btn = dialog.findViewById(R.id.btn);
        LinearLayout unsuccessful_linear = dialog.findViewById(R.id.unsuccessful_linear);
        TextView call_support = dialog.findViewById(R.id.call_support);
        TextView cancel = dialog.findViewById(R.id.cancel);

        btn.setOnClickListener(v -> {
            Handler handler = new Handler();
            if (task_to_do != null)
                handler.post(task_to_do);
            dialog.dismiss();
        });

        //success
        if (pay_result) {

            btn.setText("تایید");
            int iStart, iEnd;
            Spannable spannable = new SpannableString("پرداخت با موفقیت انجام شد");
            String str = spannable.toString();
            iStart = str.indexOf("موفقیت");
            iEnd = iStart + 6;

            SpannableString ssText = new SpannableString(spannable);
            ClickableSpan clickableSpan = new ClickableSpan() {
                @Override
                public void onClick(View widget) {
                }

                @Override
                public void updateDrawState(TextPaint ds) {
                    super.updateDrawState(ds);
                    ds.setUnderlineText(false);
                    ds.setColor(context.getResources().getColor(R.color.success_dialog));
                }
            };
            ssText.setSpan(clickableSpan, iStart, iEnd, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            title_tv.setText(ssText);
            title_tv.setMovementMethod(LinkMovementMethod.getInstance());
            title_tv.setHighlightColor(Color.TRANSPARENT);
            title_tv.setEnabled(true);
        }
        //unsuccessful
        else {
            unsuccessful_linear.setVisibility(View.VISIBLE);
            cancel.setOnClickListener(v -> {
                Toasty.info(context, "Cancel Clicked :D", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            });
            call_support.setOnClickListener(v -> {
                Toasty.info(context, "Call To Support :D", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            });
            btn.setText("تلاش مجدد");
            int iStart, iEnd;
            Spannable spannable = new SpannableString("پرداخت ناموفق !");
            String str = spannable.toString();
            iStart = str.indexOf("ناموفق !");
            iEnd = iStart + 8;

            SpannableString ssText = new SpannableString(spannable);
            ClickableSpan clickableSpan = new ClickableSpan() {
                @Override
                public void onClick(View widget) {
                }

                @Override
                public void updateDrawState(TextPaint ds) {
                    super.updateDrawState(ds);
                    ds.setUnderlineText(false);
                    ds.setColor(context.getResources().getColor(R.color.failed_dialog));
                }
            };
            ssText.setSpan(clickableSpan, iStart, iEnd, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            title_tv.setText(ssText);
            title_tv.setMovementMethod(LinkMovementMethod.getInstance());
            title_tv.setHighlightColor(Color.TRANSPARENT);
            title_tv.setEnabled(true);
        }


        dialog.show();

    }

    public Dialog inRestaurant(Activity context) {
        Dialog dialog = new Dialog(context);
        dialog.setContentView(R.layout.dialog_in_restaurant);


        dialog.show();
        return dialog;
    }

}
