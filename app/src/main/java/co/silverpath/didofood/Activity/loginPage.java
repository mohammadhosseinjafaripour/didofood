package co.silverpath.didofood.Activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import co.silverpath.didofood.R;

import com.jkb.vcedittext.VerificationCodeEditText;
import com.stfalcon.smsverifycatcher.OnSmsCatchListener;
import com.stfalcon.smsverifycatcher.SmsVerifyCatcher;

import java.util.ArrayList;
import java.util.List;

import co.silverpath.didofood.amir.adapter.SpinnerAdapter;
import co.silverpath.didofood.amir.model_fake.FoodCategoryModel;
import io.github.inflationx.viewpump.ViewPumpContextWrapper;
import pl.rjuszczyk.panorama.viewer.PanoramaGLSurfaceView;

public class loginPage extends Activity implements View.OnClickListener {


    RelativeLayout nextLevelContue;
    RelativeLayout pictureOflogin;
    RelativeLayout countryPicker;
    RelativeLayout timerforShowTime;
    TextView titleAplication;
    TextView decriptionAplication;
    TextView sendCodeTimer;
    TextView sendAgainCode;
    TextView sentCode;
    LinearLayout titleEnterPhone;
    TextView showPhoneForVarify;
    TextView notValidCode;
    EditText phoneNumber;
    LinearLayout LinearEnterPhone;
    LinearLayout verifyCode;
    RelativeLayout LinearLayoutMain;
    ImageView backButten;
    int state = 0;


    String comlateverification = null;

    PanoramaGLSurfaceView panoramaGLSurfaceView;

    private VerificationCodeEditText verificationCodeEditText;


    private Spinner spinner;
    private SpinnerAdapter spinnerAdapter;
    private List<FoodCategoryModel> foodCategoryModelList = new ArrayList<>();
    int time = 50;
    final int sdk = android.os.Build.VERSION.SDK_INT;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(ViewPumpContextWrapper.wrap(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_page);

        nextLevelContue = findViewById(R.id.nextLevelContue);
        pictureOflogin = findViewById(R.id.pictureOflogin);
        titleAplication = findViewById(R.id.titleAplication);
        decriptionAplication = findViewById(R.id.decriptionAplication);
        phoneNumber = findViewById(R.id.phoneNumber);
        countryPicker = findViewById(R.id.countryPicker);
        LinearEnterPhone = findViewById(R.id.LinearEnterPhone);
        timerforShowTime = findViewById(R.id.timerforShowTime);
        sendCodeTimer = findViewById(R.id.sendCodeTimer);
        sendAgainCode = findViewById(R.id.sendAgainCode);
        titleEnterPhone = findViewById(R.id.titleEnterPhone);
        sentCode = findViewById(R.id.sentCode);
        showPhoneForVarify = findViewById(R.id.showPhoneForVarify);
        verifyCode = findViewById(R.id.verifyCode);
        notValidCode = findViewById(R.id.notValidCode);
        LinearLayoutMain = findViewById(R.id.LinearLayoutMain);
        panoramaGLSurfaceView = findViewById(R.id.panorama);
        panoramaGLSurfaceView.onResume();
        backButten = findViewById(R.id.backButten);
        nextLevelContue.setOnClickListener(this);
        sendCodeTimer.setOnClickListener(this);
        sendAgainCode.setOnClickListener(this);
        sentCode.setOnClickListener(this);
        backButten.setOnClickListener(this);

        spinner = findViewById(R.id.spinner);
        spinnerAdapter = new SpinnerAdapter(this, foodCategoryModelList);


        setSpinner();


        SmsVerifyCatcher smsVerifyCatcher = new SmsVerifyCatcher(this, new OnSmsCatchListener<String>() {
            @Override
            public void onSmsCatch(String message) {
                Log.i("message", message);
//                String code = parseCode(message);//Parse verification code
//                etCode.setText(code);//set code in edit text
                //then you can send verification code to server
            }
        });


        verificationCodeEditText = (VerificationCodeEditText) findViewById(R.id.edittextEnterText);
        verificationCodeEditText.setOnVerificationCodeChangedListener(new VerificationCodeEditText
                .OnVerificationCodeChangedListener() {

            @Override
            public void onVerCodeChanged(CharSequence s, int start, int before, int count) {

                Log.i("count", "" + count);
                if (count == 0) {
                    final int sdk = android.os.Build.VERSION.SDK_INT;
                    if (sdk < android.os.Build.VERSION_CODES.JELLY_BEAN) {
                        nextLevelContue.setBackgroundDrawable(ContextCompat.getDrawable(loginPage.this, R.drawable.btn_with_corner_shadow));
                    } else {
                        nextLevelContue.setBackground(ContextCompat.getDrawable(loginPage.this, R.drawable.btn_with_corner_shadow));
                    }
                }
            }

            @Override
            public void onInputCompleted(CharSequence s) {


                comlateverification = s.toString();

                final int sdk = android.os.Build.VERSION.SDK_INT;
                if (sdk < android.os.Build.VERSION_CODES.JELLY_BEAN) {
                    nextLevelContue.setBackgroundDrawable(ContextCompat.getDrawable(loginPage.this, R.drawable.btn_with_corner));
                } else {
                    nextLevelContue.setBackground(ContextCompat.getDrawable(loginPage.this, R.drawable.btn_with_corner));
                }

            }
        });

    }

    public void StartTimer() {

        new CountDownTimer(50000, 1000) {

            public void onTick(long millisUntilFinished) {
                sendCodeTimer.setText("0:" + checkDigit(time));
                time--;
            }

            public void onFinish() {
                sendCodeTimer.setText("");
                sendAgainCode.setVisibility(View.VISIBLE);
            }

        }.start();


    }

    public String checkDigit(int number) {
        return number <= 9 ? "0" + number : String.valueOf(number);
    }


    private void setSpinner() {
        foodCategoryModelList.add(new FoodCategoryModel(R.drawable.ir, ""));
        foodCategoryModelList.add(new FoodCategoryModel(R.drawable.is, ""));


        spinner.setAdapter(spinnerAdapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
// recyclerViewAdapter.setFoodTypeForFiltering(foodCategoryModelList.get(i).getFoodType());
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    @Override
    public void onBackPressed() {
        if (state == 1) {
            backPage();

        } else {
            finish();
        }
    }

    public void backPage() {
        state = 0;
        pictureOflogin.setVisibility(View.VISIBLE);
        titleAplication.setVisibility(View.VISIBLE);
        decriptionAplication.setVisibility(View.VISIBLE);
        countryPicker.setVisibility(View.VISIBLE);
        LinearEnterPhone.setVisibility(View.VISIBLE);

        sentCode.setVisibility(View.GONE);
        sendCodeTimer.setVisibility(View.GONE);
        titleEnterPhone.setVisibility(View.GONE);
        showPhoneForVarify.setVisibility(View.GONE);
        verifyCode.setVisibility(View.GONE);
        sendAgainCode.setVisibility(View.GONE);


        if (sdk < android.os.Build.VERSION_CODES.JELLY_BEAN) {
            nextLevelContue.setBackgroundDrawable(ContextCompat.getDrawable(loginPage.this, R.drawable.btn_with_corner));
            LinearLayoutMain.setBackgroundDrawable(ContextCompat.getDrawable(this, R.color.yellowLight));


        } else {
            nextLevelContue.setBackground(ContextCompat.getDrawable(loginPage.this, R.drawable.btn_with_corner));
            LinearLayoutMain.setBackground(ContextCompat.getDrawable(this, R.color.yellowLight));

        }
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.backButten:
                backPage();


                break;
            case R.id.sendAgainCode:
                time = 50;
                StartTimer();
                sendCodeTimer.setVisibility(View.VISIBLE);
                sendAgainCode.setVisibility(View.GONE);

                break;
            case R.id.nextLevelContue:

//                Editable phoneNumberUser = phoneNumber.getText().get;

                switch (state) {
                    case 0:
                        if (!phoneNumber.getText().equals("") && phoneNumber.length() == 10) {


                            state = 1;
                            StartTimer();

                            pictureOflogin.setVisibility(View.GONE);
                            titleAplication.setVisibility(View.GONE);
                            decriptionAplication.setVisibility(View.GONE);
                            countryPicker.setVisibility(View.GONE);
                            LinearEnterPhone.setVisibility(View.GONE);
                            sentCode.setVisibility(View.VISIBLE);
                            sendCodeTimer.setVisibility(View.VISIBLE);
                            titleEnterPhone.setVisibility(View.VISIBLE);
                            showPhoneForVarify.setVisibility(View.VISIBLE);
                            verifyCode.setVisibility(View.VISIBLE);


//                             nextLevelContue.setBackground(getResources().getDrawable(R.id.b));

//                             timerforShowTime.setVisibility(View.VISIBLE);


                            if (sdk < android.os.Build.VERSION_CODES.JELLY_BEAN) {
                                nextLevelContue.setBackgroundDrawable(ContextCompat.getDrawable(this, R.drawable.btn_with_corner_shadow));
                                LinearLayoutMain.setBackgroundDrawable(ContextCompat.getDrawable(this, R.color.white));
                            } else {
                                nextLevelContue.setBackground(ContextCompat.getDrawable(this, R.drawable.btn_with_corner_shadow));
                                LinearLayoutMain.setBackground(ContextCompat.getDrawable(this, R.color.white));
                            }


                        }
                        break;

                    case 1:

                        if (comlateverification.length() != 5) {
                            notValidCode.setVisibility(View.VISIBLE);
                        } else {


                        }


                        break;
                }


                break;


            default:
                return;

        }
    }

}
