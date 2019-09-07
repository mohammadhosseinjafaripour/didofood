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
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import co.silverpath.didofood.R;

import com.jkb.vcedittext.VerificationCodeEditText;
import com.stfalcon.smsverifycatcher.OnSmsCatchListener;
import com.stfalcon.smsverifycatcher.SmsVerifyCatcher;

import java.util.ArrayList;
import java.util.List;

import co.silverpath.didofood.amir.adapter.SpinnerAdapter;
import co.silverpath.didofood.amir.model_fake.FoodCategoryModel;
import co.silverpath.didofood.api.models.request.RequestSendActivation;
import co.silverpath.didofood.api.models.request.RequestsendActivationCode;
import co.silverpath.didofood.api.models.result.GetCustomerProfileInfoResult;
import co.silverpath.didofood.api.services.IApiResult;
import co.silverpath.didofood.api.services.didofoodCustomerRegisteration;
import co.silverpath.didofood.api.services.didofoodCustomersService;
import co.silverpath.didofood.preference.SharedPreference;
import co.silverpath.didofood.utils.SpCustomToast;
import io.github.inflationx.viewpump.ViewPumpContextWrapper;
import pl.rjuszczyk.panorama.viewer.PanoramaGLSurfaceView;
import retrofit2.Call;
import retrofit2.Response;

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
    LinearLayout LinearLayoutMain;
    ImageView backButten;
    int state = 0;
    TextView codeCounrtyTextView;

    SpCustomToast spCustomToast;;
    String comlateverification = null;

    PanoramaGLSurfaceView panoramaGLSurfaceView;

    private VerificationCodeEditText verificationCodeEditText;


    private Spinner spinner;
    private SpinnerAdapter spinnerAdapter;
    private List<FoodCategoryModel> foodCategoryModelList = new ArrayList<>();
    int time = 50;
    final int sdk = android.os.Build.VERSION.SDK_INT;


    int codeCountry=1;
    int codeCodeCountry = 98;

    SmsVerifyCatcher smsVerifyCatcher;
    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(ViewPumpContextWrapper.wrap(newBase));
    }


    @Override
    protected void onStart() {
        super.onStart();
        smsVerifyCatcher.onStart();
    }

    @Override
    protected void onStop() {
        super.onStop();
        smsVerifyCatcher.onStop();
    }


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        smsVerifyCatcher.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_page);

        nextLevelContue = findViewById(R.id.nextLevelContue);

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

        codeCounrtyTextView = findViewById(R.id.codeCounrtyTextView);

        nextLevelContue.setOnClickListener(this);
        sendCodeTimer.setOnClickListener(this);
        sendAgainCode.setOnClickListener(this);
        sentCode.setOnClickListener(this);
        backButten.setOnClickListener(this);

        spinner = findViewById(R.id.spinner);
        spinnerAdapter = new SpinnerAdapter(this, foodCategoryModelList);

        spCustomToast =new SpCustomToast(this);
        setSpinner();

        SharedPreference.getInstance().setIsLogin(true);
        SharedPreference.getInstance().setAccessToken("CfDJ8NAy-byZrwtDq1PynHIUclx70kPkSKxLw3Cjp310pL3baHKeze2bxkvR_8IH3Nlwkw5fospqPgi8SZvpYHunzT7JDxJ5W-efy1yGPq5jqTKo8NpMSRVo8B4zGB8GziNC2_FvbS3Scjsn8DXpZg3bzf6-QbAefc3mTEGvwkQEWEmOcn_XNiVLnA4hAEYIGQtlI8keqgXGdOGDdJz1uIeTMg8uf3aLKtMTZRbHg4njrbuIdjGhvWJej-tA46v7gD7DodotyBjMIv9cO-kiYKpFTa8bBj4stCcqTyNGcUhPXw4C5_ZuPZ1mJ38o7YteLOnhdDEoEEiZcG7ygkWY6HF8YYaRFLvZ4HDnbhnlNe0vW25eRUnMYRQEPuwyrLrlyTCEQeQWNX8giso3Bqrlt5XRcpUzte-ekPS_rJZtdnRt6AQ0yxNU02D7EyBjbvRQ_NlutLt5AQqF0VS_raZobt2hb9AUqguSBbDDrpn85w8dlzkkPaP9WDBPSTj5siGQCHGM6cT1lfM8iYCDvajoGJVnptdDOm2_gS2dKd2DuBOWQ4Bp7STAiWE5eyBO6zEcwjSNOHLOvV00JKxqzmgeaYjd4ik_-KlII7TerUYzDR9GWP3JiY7fT2tR955ArJzSC6RbBRLmoYODafWAT2i23lEw-ZX0AuDKqcrs5HjUMvt2oCk5ryV0PYz8rfipI_zJTVLJuA");


        SharedPreference.getInstance().setRefreshToken("");
//        Log.i("SharedPreference",SharedPreference.getInstance().getAccessToken());
//        Log.i("SharedPreference",""+SharedPreference.getInstance().getIsLogin());
//        Log.i("SharedPreference",""+SharedPreference.getInstance().getRefreshToken());

         smsVerifyCatcher = new SmsVerifyCatcher(this, new OnSmsCatchListener<String>() {
            @Override
            public void onSmsCatch(String message) {
                Log.i("messagemessagemessage", message);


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
        time=50;
        CountDownTimer countDownTimer ;
         countDownTimer =new CountDownTimer(50000, 1000) {

            public void onTick(long millisUntilFinished) {
                sendCodeTimer.setText("0:" + checkDigit(time));
                time--;
                Log.i("",""+time);
                if(time==0||time==00){
                    return;
                }

            }

            public void onFinish() {

                sendCodeTimer.setText("");
                if(state!=0){
                    sendAgainCode.setVisibility(View.VISIBLE);
                }
            }

        }.start();


    }

    public String checkDigit(int number) {
        return number <= 9 ? "0" + number : String.valueOf(number);
    }


    private void setSpinner() {
        foodCategoryModelList.add(new FoodCategoryModel(R.drawable.ir, ""));
//        foodCategoryModelList.add(new FoodCategoryModel(R.drawable.ir, ""));


        spinner.setAdapter(spinnerAdapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

                if(i==0){
                    codeCountry = 1;
                    codeCodeCountry = 98;
                    codeCounrtyTextView.setText("+98");
                }else {
                    codeCountry = 2;
                    codeCodeCountry = 90;
                    codeCounrtyTextView.setText("+90");
                }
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



    //متدی فرستادن شماره موبایل به سرور
    private void getProfileData() {
//        spLoader();
        Log.i("codeCountry"," "+codeCountry);
        RequestSendActivation requestSendActivation = new RequestSendActivation();
        requestSendActivation.setCountryId(codeCountry);
        requestSendActivation.setMobile(phoneNumber.getText().toString());

        new didofoodCustomerRegisteration(this).Request_resetPass(requestSendActivation,new IApiResult<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();
                    spCustomToast.whiteToast("کد تایید با موفقیت ارسال شد");

                    state = 1;
                    StartTimer();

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
                        nextLevelContue.setBackgroundDrawable(ContextCompat.getDrawable(loginPage.this, R.drawable.btn_with_corner_shadow));
                        LinearLayoutMain.setBackgroundDrawable(ContextCompat.getDrawable(loginPage.this, R.color.white));
                    } else {
                        nextLevelContue.setBackground(ContextCompat.getDrawable(loginPage.this, R.drawable.btn_with_corner_shadow));
                        LinearLayoutMain.setBackground(ContextCompat.getDrawable(loginPage.this, R.color.white));
                    }




                } else {
                    spCustomToast.redToast("عملیات با خطا مواجه شد");
//                    spLoader.dismiss();
                }

            }

            @Override
            public void onFailure() {
//                spLoader.dismiss();
                spCustomToast.redToast("عملیات با خطا مواجه شد");
            }

            @Override
            public void unableToConnection() {
//                spLoader.dismiss();
                spCustomToast.redToast("عملیات با خطا مواجه شد");
            }
        });
    }


    private void send_activation_code() {
//        spLoader();
        RequestsendActivationCode requestsendActivationCode = new RequestsendActivationCode();
        requestsendActivationCode.setCode(comlateverification);
        requestsendActivationCode.setMobile(phoneNumber.getText().toString());

        new didofoodCustomerRegisteration(this).send_activation_code(requestsendActivationCode,new IApiResult<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();
                    spCustomToast.whiteToast("با موفقیت وارد شدید ");

                } else {
//                    spLoader.dismiss();
                    spCustomToast.redToast("عملیات با خطا مواجه شد");
                }

            }

            @Override
            public void onFailure() {
//                spLoader.dismiss();
                spCustomToast.redToast("عملیات با خطا مواجه شد");
            }

            @Override
            public void unableToConnection() {
//                spLoader.dismiss();
                spCustomToast.redToast("عملیات با خطا مواجه شد");
            }
        });
    }




    public void backPage() {
        state = 0;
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

        verificationCodeEditText.clearComposingText();
        verificationCodeEditText.setText("");

        if (sdk < android.os.Build.VERSION_CODES.JELLY_BEAN) {
            nextLevelContue.setBackgroundDrawable(ContextCompat.getDrawable(loginPage.this, R.drawable.btn_with_corner));
            LinearLayoutMain.setBackgroundDrawable(ContextCompat.getDrawable(this, R.color.transparent));


        } else {
            nextLevelContue.setBackground(ContextCompat.getDrawable(loginPage.this, R.drawable.btn_with_corner));
            LinearLayoutMain.setBackground(ContextCompat.getDrawable(this, R.color.transparent));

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
                send_activation_code();
                break;
            case R.id.nextLevelContue: {



//                Editable phoneNumberUser = phoneNumber.getText().get;

                switch (state) {
                    case 0: {

                        if (!phoneNumber.getText().toString().equals("") && phoneNumber.length() == 10) {
                            getProfileData();


                        }else if(phoneNumber.length() == 10){
                            spCustomToast.redToast("لطفا شماره همراه خود را درست وارد کنید");
                        }else if(phoneNumber.getText().toString().equals("")){
                            spCustomToast.redToast("لطفا شماره همراه خود را وارد کنید");
                        }
                    }
                    break;

                    case 1:

                        if (comlateverification.length() != 5) {
                            notValidCode.setVisibility(View.VISIBLE);

                        } else {
                            send_activation_code();

                        }


                        break;
                }


                break;
            }

            default:
                return;

        }
    }

}
