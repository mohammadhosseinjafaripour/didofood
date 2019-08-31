package co.silverpath.didofood;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import co.silverpath.didofood.utils.ColorAnimator;
import es.dmoral.toasty.Toasty;
import ir.mirrajabi.persiancalendar.PersianCalendarView;
import ir.mirrajabi.persiancalendar.core.PersianCalendarHandler;
import ir.mirrajabi.persiancalendar.core.interfaces.OnMonthChangedListener;
import ir.mirrajabi.persiancalendar.core.models.PersianDate;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;


public class ReserveSingleActivity extends AppCompatActivity {

    Button information, tables, comments;
    Boolean flag_info = false, flag_tables = true, flag_comments = false;
    int animation_time = 200;
    LinearLayout tables_linear, information_linear, opinion_linear;
    ImageView prev, next, decrease, increase;
    TextView dayofyear, reservation_count;
    PersianCalendarView persian_calendar;
    PersianCalendarHandler calendar;
    String selected_user = "1";
    Animation anim;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reserve_single);
        findView();
        init();
        prepareRecyclerView();
        prepareNumeric();
        clickListener();
        prepareCalendar();
        prepareOpinionRecyclerView();
        timeDeIncrease();


    }


    public void timeDeIncrease() {
        decrease.setOnClickListener(v -> {
            v.startAnimation(anim);
            if (selected_user.equals("1")) {
                Toasty.warning(ReserveSingleActivity.this, "تعداد نفرات نمی تواند کمتر از یک نفر باشد.", Toasty.LENGTH_SHORT).show();
                return;
            }
            selected_user = String.valueOf(Integer.parseInt(selected_user) - 1);
            reservation_count.setText(selected_user + " نفر ");
        });

        increase.setOnClickListener(v -> {
            v.startAnimation(anim);
            selected_user = String.valueOf(Integer.parseInt(selected_user) + 1);
            reservation_count.setText(selected_user + " نفر ");
        });
    }

    public void prepareCalendar() {
        calendar = persian_calendar.getCalendar();
        PersianDate today = calendar.getToday();

        String nameOfMonth = PersianCalendarHandler.getInstance(ReserveSingleActivity.this).getMonthName(today);
        String year = calendar.formatNumber(today.getYear());

        dayofyear.setText(nameOfMonth + " " + year);


        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                persian_calendar.goToNextMonth();
            }
        });
        prev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                persian_calendar.goToPreviousMonth();
            }
        });


        persian_calendar.setOnMonthChangedListener(new OnMonthChangedListener() {
            @Override
            public void onChanged(PersianDate date) {
                String nameOfMonth = PersianCalendarHandler.getInstance(ReserveSingleActivity.this).getMonthName(date);
                String year = calendar.formatNumber(date.getYear());

                dayofyear.setText(nameOfMonth + " " + year);
            }
        });
    }

    public void clickListener() {
        information.setOnClickListener(v -> {
            informationAnimation(v);
            if (flag_info) {
                information_linear.setVisibility(View.VISIBLE);
                tables_linear.setVisibility(View.GONE);
                opinion_linear.setVisibility(View.GONE);
            }

        });
        tables.setOnClickListener(v -> {
            tablesAnimation(v);
            if (flag_tables) {
                tables_linear.setVisibility(View.VISIBLE);
                information_linear.setVisibility(View.GONE);
            }
        });
        comments.setOnClickListener(v -> {
            commentsAnimation(v);
            if (flag_comments) {
                information_linear.setVisibility(View.GONE);
                tables_linear.setVisibility(View.GONE);
                opinion_linear.setVisibility(View.VISIBLE);
            }
        });
    }

    public void informationAnimation(View v) {
        if (flag_comments || flag_tables) {
            comments.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            comments.setTextColor(Color.parseColor("#80000000"));
            tables.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            tables.setTextColor(Color.parseColor("#80000000"));
            flag_tables = false;
            flag_comments = false;
        }

        if (!flag_info) {
            ObjectAnimator animator = ColorAnimator.ofBackgroundColor(v, getResources().getColor(R.color.btn_gray), getResources().getColor(R.color.btn_cyan));
            animator.setDuration(animation_time);
            animator.start();
            animator.addListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {

                }

                @Override
                public void onAnimationEnd(Animator animation) {
                    information.setBackgroundResource(R.drawable.circle_btn_reserve);
                    information.setTextColor(getResources().getColor(android.R.color.white));
                }

                @Override
                public void onAnimationCancel(Animator animation) {

                }

                @Override
                public void onAnimationRepeat(Animator animation) {

                }
            });
        }
        flag_info = true;

    }

    public void tablesAnimation(View v) {
        if (flag_comments || flag_info) {
            comments.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            comments.setTextColor(Color.parseColor("#80000000"));
            information.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            information.setTextColor(Color.parseColor("#80000000"));
            flag_info = false;
            flag_comments = false;
        }

        if (!flag_tables) {
            ObjectAnimator animator = ColorAnimator.ofBackgroundColor(v, getResources().getColor(R.color.btn_gray), getResources().getColor(R.color.btn_cyan));
            animator.setDuration(animation_time);
            animator.start();
            animator.addListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {

                }

                @Override
                public void onAnimationEnd(Animator animation) {
                    tables.setBackgroundResource(R.drawable.circle_btn_reserve);
                    tables.setTextColor(getResources().getColor(android.R.color.white));
                }

                @Override
                public void onAnimationCancel(Animator animation) {

                }

                @Override
                public void onAnimationRepeat(Animator animation) {

                }
            });
        }
        flag_tables = true;

    }

    public void commentsAnimation(View v) {
        if (flag_tables || flag_info) {
            tables.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            tables.setTextColor(Color.parseColor("#80000000"));
            information.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            information.setTextColor(Color.parseColor("#80000000"));
            flag_info = false;
            flag_tables = false;
        }

        if (!flag_comments) {
            ObjectAnimator animator = ColorAnimator.ofBackgroundColor(v, getResources().getColor(R.color.btn_gray), getResources().getColor(R.color.btn_cyan));
            animator.setDuration(animation_time);
            animator.start();
            animator.addListener(new Animator.AnimatorListener() {
                @Override
                public void onAnimationStart(Animator animation) {

                }

                @Override
                public void onAnimationEnd(Animator animation) {
                    comments.setBackgroundResource(R.drawable.circle_btn_reserve);
                    comments.setTextColor(getResources().getColor(android.R.color.white));
                }

                @Override
                public void onAnimationCancel(Animator animation) {

                }

                @Override
                public void onAnimationRepeat(Animator animation) {

                }
            });
        }
        flag_comments = true;

    }

    public void prepareNumeric() {
        NumberPicker np = findViewById(R.id.number);
        np.setMinValue(1);
        np.setMaxValue(100);
        setNumberPickerTextColor(np, Color.parseColor("#292f54"));
        np.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() {
            @Override
            public void onValueChange(NumberPicker picker, int oldVal, int newVal) {
            }
        });
    }

    public void prepareRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.month_recycler);
        List<ReserveModel> reserveModels = new ArrayList<>();
        /*temp data*/
        reserveModels.add(new ReserveModel("شنبه", "۸:۰۰ - ۲۲۰۰"));
        reserveModels.add(new ReserveModel("یک شنبه", "۸:۰۰ - ۲۲۰۰"));
        reserveModels.add(new ReserveModel("دو شنبه", "۸:۰۰ - ۲۲۰۰"));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ReserveRecyclerViewAdapter adapter = new ReserveRecyclerViewAdapter(this, reserveModels);
        adapter.setClickListener(new ReserveRecyclerViewAdapter.ItemClickListener() {
            @Override
            public void onItemClick(View view, int position) {

            }
        });
        recyclerView.setAdapter(adapter);
    }


    public void prepareOpinionRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.opinion_RecyclerView);
        List<OpinionModel> opinionModels = new ArrayList<>();
        /*temp data*/
        opinionModels.add(new OpinionModel("مسعود", "3.5", "15 دقیقه پیش", "سفارش شما در حال پیگیری است به مامور ارسال بزودی ارسال میشود."));
        opinionModels.add(new OpinionModel("مسعود", "3.5", "15 دقیقه پیش", "سفارش شما در حال پیگیری است به مامور ارسال بزودی ارسال میشود."));
        opinionModels.add(new OpinionModel("مسعود", "3.5", "15 دقیقه پیش", "سفارش شما در حال پیگیری است به مامور ارسال بزودی ارسال میشود."));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        OpinionRecyclerViewAdapter adapter = new OpinionRecyclerViewAdapter(this, opinionModels);
        adapter.setClickListener(new OpinionRecyclerViewAdapter.ItemClickListener() {
            @Override
            public void onItemClick(View view, int position) {

            }
        });
        recyclerView.setAdapter(adapter);
    }

    public static void setNumberPickerTextColor(NumberPicker numberPicker, int color) {

        try {
            Field selectorWheelPaintField = numberPicker.getClass()
                    .getDeclaredField("mSelectorWheelPaint");
            selectorWheelPaintField.setAccessible(true);
            ((Paint) selectorWheelPaintField.get(numberPicker)).setColor(color);
        } catch (NoSuchFieldException e) {

        } catch (IllegalAccessException e) {

        } catch (IllegalArgumentException e) {
        }

        final int count = numberPicker.getChildCount();
        for (int i = 0; i < count; i++) {
            View child = numberPicker.getChildAt(i);
            if (child instanceof EditText)
                ((EditText) child).setTextColor(color);
        }
        numberPicker.invalidate();
    }

    public void init() {
        anim = AnimationUtils.loadAnimation(this, R.anim.scale);
    }

    public void findView() {

        information = findViewById(R.id.information);
        tables = findViewById(R.id.tables);
        comments = findViewById(R.id.comments);

        information_linear = findViewById(R.id.information_linear);
        tables_linear = findViewById(R.id.tables_linear);
        opinion_linear = findViewById(R.id.opinion_linear);

        next = findViewById(R.id.next);
        prev = findViewById(R.id.prev);
        dayofyear = findViewById(R.id.dayofyear);

        persian_calendar = findViewById(R.id.persian_calendar);

        decrease = findViewById(R.id.decrease);
        increase = findViewById(R.id.increase);
        reservation_count = findViewById(R.id.reservation_count);

    }
}
