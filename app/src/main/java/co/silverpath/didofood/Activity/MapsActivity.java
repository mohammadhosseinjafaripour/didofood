package co.silverpath.didofood.Activity;


import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balysv.materialripple.MaterialRippleLayout;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.places.Place;
import com.google.android.gms.location.places.PlaceBuffer;
import com.google.android.gms.location.places.Places;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.floatingactionbutton.FloatingActionButton;


import java.io.IOException;
import java.util.List;
import java.util.Locale;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import co.silverpath.didofood.App;
import co.silverpath.didofood.R;
import co.silverpath.didofood.amir.adapter.PlaceArrayAdapter;
import co.silverpath.didofood.utils.ConnectivityReceiver;


public class MapsActivity extends FragmentActivity implements OnMapReadyCallback,
        GoogleApiClient.ConnectionCallbacks,
        GoogleApiClient.OnConnectionFailedListener,
        ConnectivityReceiver.ConnectivityReceiverListener{

    private GoogleMap mMap;
    GoogleApiClient mGoogleApiClient;
    LocationRequest mLocationRequest;
    LocationManager locationManager, locationManager2, manager;
    LocationListener locationListener, locationListener2;
    ImageView currentMarker, logo2;
    TextView gpsTxt, addressTxt;
//    RippleBackground backRipple;
    Dialog dialog_internet_connection;

    Double lat, lng;
    private String latitude, longitude;
    Boolean first = true, closeDialog = false, logoAnimation = true, marker = false, search = false, isLocate = false;
    RelativeLayout main, backLayout, searchBackLayout, back,layout_main_search;
    MaterialRippleLayout requestBtn;
    LinearLayout logoLayout, searchBtn;
    FloatingActionButton currentFab,share_btn;
    AutoCompleteTextView searchTxt;
    ImageView searchIcon;
//    MyToast mToast;
    Handler ha;
    View view, s;
    String finalAddress = "";
    double lat_pelato=0,lng_pelato=0;
    String pelato_name="";

    private static final int PERMISSIONS_REQUEST_READ_PHONE_STATE = 999;

    //SEARCH LOCATION
    private static final int GOOGLE_API_CLIENT_ID = 0;
    private AutoCompleteTextView mAutocompleteTextView;
    private PlaceArrayAdapter mPlaceArrayAdapter;
    private static final LatLngBounds BOUNDS_MOUNTAIN_VIEW = new LatLngBounds(
            new LatLng(37.398160, -122.180831), new LatLng(37.430610, -121.972090));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String languageToLoad = "fa";
        final Locale locale = new Locale(languageToLoad);
        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.locale = locale;
        getBaseContext().getResources().updateConfiguration(config,
                getBaseContext().getResources().getDisplayMetrics());

        setContentView(R.layout.activity_maps);
        Change_Status_Bar_Color();


        try {
            Intent intent=getIntent();
            lat_pelato=intent.getDoubleExtra("lat",0);
            lng_pelato=intent.getDoubleExtra("lng",0);
            pelato_name=intent.getStringExtra("p_name");
        }catch (Exception e){}

//        mToast = new MyToast(this, 2600, Gravity.BOTTOM);
//        backRipple = findViewById(R.id.back_content);
        share_btn = findViewById(R.id.share_btn);
        main = findViewById(R.id.main);
        back = findViewById(R.id.back_btn);
        backLayout = findViewById(R.id.back_layout);
        view = findViewById(R.id.view);
        logoLayout = findViewById(R.id.logo_layout);
        gpsTxt = findViewById(R.id.gps_txt);
        addressTxt = findViewById(R.id.address);
        searchBtn = findViewById(R.id.search_Btn);
        searchBackLayout = findViewById(R.id.mab_search_layout);
        searchTxt = findViewById(R.id.auto_complete_textView);
        s = findViewById(R.id.space);
        searchIcon = findViewById(R.id.search_icon);
        requestBtn = findViewById(R.id.request_btn);
        currentFab = findViewById(R.id.current_fab);
        currentMarker = findViewById(R.id.current_marker);
        layout_main_search = findViewById(R.id.layout_main_search);
        logo2 = findViewById(R.id.logo2);


        //Change status bar color
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(Color.parseColor("#ed1b24"));
            window.setNavigationBarColor(Color.parseColor("#17181c"));
        }

        main.setEnabled(false);

        manager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        checker();

        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            checkLocationPermission();
        }

        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

        mGoogleApiClient = new GoogleApiClient.Builder(MapsActivity.this)
                .addApi(Places.GEO_DATA_API)
                .enableAutoManage(this, GOOGLE_API_CLIENT_ID, this)
                .addConnectionCallbacks(this)
                .build();
        mAutocompleteTextView = findViewById(R.id.auto_complete_textView);
        mAutocompleteTextView.setThreshold(3);
        mAutocompleteTextView.setOnItemClickListener(mAutocompleteClickListener);
//        Typeface type = Typeface.createFromAsset(getAssets(), "mysans.ttf");
//        mAutocompleteTextView.setTypeface(type);
        mPlaceArrayAdapter = new PlaceArrayAdapter(this, android.R.layout.simple_list_item_1,
                BOUNDS_MOUNTAIN_VIEW, null);
        mAutocompleteTextView.setAdapter(mPlaceArrayAdapter);


        currentFab.setOnClickListener(v -> {

            if (lat_pelato!=0 && lng_pelato!=0){
                searchResult(lat_pelato,lng_pelato);
                return;
            }
            goToCurrent();
        });


        //رفتن به صفحه سرچ همرا با اطلاعات لوکیشن
        requestBtn.setOnClickListener(v -> {
            Intent returnIntent = new Intent();
            returnIntent.putExtra("latitude", latitude);
            returnIntent.putExtra("longitude", longitude);
            returnIntent.putExtra("finalAddress", finalAddress);
            setResult(Activity.RESULT_OK, returnIntent);
            finish();
        });


        share_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (latitude!=null && longitude!=null && finalAddress!=null && !finalAddress.equals("")){
                    String shareBody = "نشانی: "+finalAddress+"\n"+"\n"+"نمایش روی نقشه: "+"\n"+"http://maps.google.com/maps?q=loc:" + latitude + "," + longitude;
                    Intent sharingIntent = new Intent(Intent.ACTION_SEND);
                    sharingIntent.setType("text/plain");
                    sharingIntent.putExtra(Intent.EXTRA_SUBJECT, "پلارت");
                    sharingIntent.putExtra(Intent.EXTRA_TEXT, shareBody);
                    startActivity(Intent.createChooser(sharingIntent, "اشتراک از طریق"));
                    return;
                }

                if (lat_pelato!=0 && lng_pelato!=0 && !pelato_name.equals("") && !finalAddress.equals("")){
                    String shareBody = "نام پلاتو: "+pelato_name+"\n"+"نشانی: "+finalAddress+"\n"+"\n"+"نمایش روی نقشه: "+"\n"+"http://maps.google.com/maps?q=loc:" + lat_pelato + "," + lng_pelato;
                    Intent sharingIntent = new Intent(Intent.ACTION_SEND);
                    sharingIntent.setType("text/plain");
                    sharingIntent.putExtra(Intent.EXTRA_SUBJECT, "پلارت");
                    sharingIntent.putExtra(Intent.EXTRA_TEXT, shareBody);
                    startActivity(Intent.createChooser(sharingIntent, "اشتراک از طریق"));
                }

            }
        });

        //Handle search click (when click on search layout)
        searchBackLayout.setOnClickListener(view1 -> searchClicked());

        //Handle search click (when click on search icon)
        searchBtn.setOnClickListener(v -> searchClicked());

        back.setOnClickListener(view -> finish());

        gpsTxt.setVisibility(View.VISIBLE);

//        backRipple.startRippleAnimation();

        final Handler handler = new Handler();
        handler.postDelayed(() -> {

            closeDialog = true;

            logoAnimation = false;

            logoLayout.setVisibility(View.GONE);
            view.setVisibility(View.GONE);

            main.setEnabled(true);
//            backRipple.stopRippleAnimation();
            backLayout.setVisibility(View.GONE);

            if (!manager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {

                try {
//                    displayPromptForEnablingGPS(CurrentLocationMapActivity.this);
//                    gpsDialog();
                } catch (Exception e) {
                }
            }

        }, 2500);


    }


    //When click on search map
    private void searchClicked() {

        if (!search) {

            searchTxt.setVisibility(View.VISIBLE);
            s.setVisibility(View.VISIBLE);
            addressTxt.setVisibility(View.GONE);
            scaleView(searchIcon, 1f, 0.5f, 1f, .5f, 250);
            searchIcon.setImageResource(R.drawable.ic_add);
            scaleView(searchIcon, 0.5f, 1f, 0.5f, 1f, 250);
            search = true;

            searchTxt.setFocusableInTouchMode(true);
            searchTxt.requestFocus();

            InputMethodManager imm = (InputMethodManager)
                    getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.toggleSoftInput(InputMethodManager.SHOW_IMPLICIT, 0);
            }

        } else {

            searchTxt.setVisibility(View.GONE);
            addressTxt.setVisibility(View.VISIBLE);
            scaleView(searchIcon, 1f, 0.5f, 1f, .5f, 250);
            s.setVisibility(View.GONE);
            searchIcon.setImageResource(R.drawable.ic_search);
            scaleView(searchIcon, 0.5f, 1f, 0.5f, 1f, 250);
            search = false;

            InputMethodManager imm = (InputMethodManager)
                    getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.toggleSoftInput(0, InputMethodManager.HIDE_IMPLICIT_ONLY);
            }
            searchTxt.setFocusableInTouchMode(false);
            searchTxt.setText("");
        }
    }

    private AdapterView.OnItemClickListener mAutocompleteClickListener
            = new AdapterView.OnItemClickListener() {
        @Override
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            final PlaceArrayAdapter.PlaceAutocomplete item = mPlaceArrayAdapter.getItem(position);
            final String placeId = String.valueOf(item.placeId);

            PendingResult<PlaceBuffer> placeResult = Places.GeoDataApi
                    .getPlaceById(mGoogleApiClient, placeId);
            placeResult.setResultCallback(mUpdatePlaceDetailsCallback);

            hideKeyboard(MapsActivity.this);
        }
    };



    //متدی برای بستن کیبورد
    public static void hideKeyboard(Activity activity) {
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(Activity.INPUT_METHOD_SERVICE);
        //Find the currently focused view, so we can grab the correct window token from it.
        View view = activity.getCurrentFocus();
        //If no view currently has focus, create a new one, just so we can grab a window token from it
        if (view == null) {
            view = new View(activity);
        }
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }


    private ResultCallback<PlaceBuffer> mUpdatePlaceDetailsCallback
            = new ResultCallback<PlaceBuffer>() {
        @Override
        public void onResult(PlaceBuffer places) {
            if (!places.getStatus().isSuccess()) {

                Toast.makeText(MapsActivity.this, "Place query did not complete. Error: " +
                        places.getStatus().toString(), Toast.LENGTH_SHORT).show();
                return;
            }
            // Selecting the first object buffer.
            final Place place = places.get(0);
            CharSequence attributions = places.getAttributions();

            Places.GeoDataApi.getPlaceById(mGoogleApiClient, place.getId())
                    .setResultCallback(new ResultCallback<PlaceBuffer>() {
                        @Override
                        public void onResult(PlaceBuffer places) {
                            if (places.getStatus().isSuccess()) {
                                final Place myPlace = places.get(0);
                                LatLng queriedLocation = myPlace.getLatLng();

                                searchResult(queriedLocation.latitude, queriedLocation.longitude);

                                searchTxt.setVisibility(View.GONE);
                                addressTxt.setVisibility(View.VISIBLE);
                                scaleView(searchIcon, 1f, 0.5f, 1f, .5f, 250);
                                s.setVisibility(View.GONE);
                                searchIcon.setImageResource(R.drawable.ic_search);
                                scaleView(searchIcon, 0.5f, 1f, 0.5f, 1f, 250);
                                search = false;
                                searchTxt.setText("");

                                if (getCurrentFocus() != null) {
                                    InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
                                    inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
                                }
                            }
                            places.release();
                        }
                    });
        }
    };

    @Override
    public void onMapReady(GoogleMap googleMap) {

        mMap = googleMap;

        mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);

        googleMap.setMapStyle(new MapStyleOptions(getResources().getString(R.string.style_json)));

        //SET DEFAULT LOCATION
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(35.6892, 51.389), 10.5f));


        if (lat_pelato!=0 && lng_pelato!=0){
            layout_main_search.setVisibility(View.GONE);
            requestBtn.setVisibility(View.GONE);
            currentMarker.setVisibility(View.GONE);
            searchResult(lat_pelato,lng_pelato);
            return;
        }

        //Initialize Google Play Services
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(this,
                    Manifest.permission.ACCESS_FINE_LOCATION)
                    == PackageManager.PERMISSION_GRANTED) {
                buildGoogleApiClient();
                mMap.setMyLocationEnabled(true);
                mMap.getUiSettings().setMyLocationButtonEnabled(false);
                mMap.getUiSettings().setZoomControlsEnabled(false);
//                mMap.setTrafficEnabled(true);
                currentLocation();
                networkCurrentLocation();
            }
        } else {
            buildGoogleApiClient();
            mMap.setMyLocationEnabled(true);
            mMap.getUiSettings().setMyLocationButtonEnabled(false);
            mMap.getUiSettings().setZoomControlsEnabled(false);
//            mMap.setTrafficEnabled(true);
            currentLocation();
            networkCurrentLocation();
        }

        mMap.setOnCameraMoveStartedListener(i -> {

            if (marker && !logoAnimation) {
                scaleView(currentMarker, 1f, 0.65f, 1f, 0.65f, 190);
            }

            marker = true;
        });

        mMap.setOnCameraIdleListener(() -> {

            if (marker && !logoAnimation) {
                scaleView(currentMarker, 0.65f, 1f, 0.65f, 1f, 140);
            }

            marker = true;

            latitude = String.valueOf(mMap.getCameraPosition().target.latitude);
            longitude = String.valueOf(mMap.getCameraPosition().target.longitude);

            setAddress(mMap.getCameraPosition().target.latitude, mMap.getCameraPosition().target.longitude);
            setAddress();

        });


        //MARKER CLICKED
        mMap.setOnMarkerClickListener(marker -> {

            /*shopList.clear();
            shopList.addAll(markerPoints);

            for (int i = 0; i < shopList.size(); i++) {

                if (marker.getTitle().equals(shopList.get(i).getShopName())) {

                    //finalAddress = markerPoints.get(i).getShopAddress();
                    //addressTxt.setText(finalAddress);
                    shopDetailDialog(i);
                    return false;
                }
            }*/
            return false;
        });


    }

    public void scaleView(View v, float startScale, float endScale, float startScale2, float endScale2, int duration) {
        Animation anim = new ScaleAnimation(
                startScale2, endScale2, // Start and end values for the X axis scaling
                startScale, endScale, // Start and end values for the Y axis scaling
                Animation.RELATIVE_TO_SELF, 0.5f, // Pivot point of X scaling
                Animation.RELATIVE_TO_SELF, 0.5f); // Pivot point of Y scaling
        anim.setFillAfter(true); // Needed to keep the result of the animation
        anim.setInterpolator(MapsActivity.this, android.R.anim.overshoot_interpolator);
        anim.setDuration(duration);
        v.startAnimation(anim);
    }

    protected synchronized void buildGoogleApiClient() {
//        mGoogleApiClient = new GoogleApiClient.Builder(this)
//                .addConnectionCallbacks(this)
//                .addOnConnectionFailedListener(this)
//                .addApi(LocationServices.API)
//                .build();
        mGoogleApiClient.connect();
    }

    // Checking if Google Play Services Available or not
    private boolean isGooglePlayServicesAvailable() {
        GoogleApiAvailability googleAPI = GoogleApiAvailability.getInstance();
        int result = googleAPI.isGooglePlayServicesAvailable(this);
        if (result != ConnectionResult.SUCCESS) {
            if (googleAPI.isUserResolvableError(result)) {
                googleAPI.getErrorDialog(this, result,
                        0).show();
            }
            return false;
        }
        return true;
    }

    public static final int MY_PERMISSIONS_REQUEST_LOCATION = 99;

    public boolean checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            // Asking user if explanation is needed
            if (ActivityCompat.shouldShowRequestPermissionRationale(this,
                    Manifest.permission.ACCESS_FINE_LOCATION)) {

                // Show an explanation to the user *asynchronously* -- don't block
                // this thread waiting for the user's response! After the user
                // sees the explanation, try again to request the permission.

                //Prompt the user once explanation has been shown
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                        MY_PERMISSIONS_REQUEST_LOCATION);


            } else {
                // No explanation needed, we can request the permission.
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                        MY_PERMISSIONS_REQUEST_LOCATION);
            }
            return false;
        } else {
            return true;
        }
    }

    @SuppressLint("RestrictedApi")
    @Override
    public void onConnected(@Nullable Bundle bundle) {

        mPlaceArrayAdapter.setGoogleApiClient(mGoogleApiClient);

        mLocationRequest = new LocationRequest();
        mLocationRequest.setInterval(1000);
        mLocationRequest.setFastestInterval(1000);
        mLocationRequest.setPriority(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        if (ContextCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            //LocationManager.FusedLocationApi.requestLocationUpdates(mGoogleApiClient, mLocationRequest, this);
        }
    }

    @Override
    public void onConnectionSuspended(int i) {

        mPlaceArrayAdapter.setGoogleApiClient(null);
    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {

        Toast.makeText(this,
                "Google Places API connection failed with error code:" +
                        connectionResult.getErrorCode(),
                Toast.LENGTH_LONG).show();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String permissions[], int[] grantResults) {
        switch (requestCode) {
            case MY_PERMISSIONS_REQUEST_LOCATION: {
                // If request is cancelled, the result arrays are empty.
                if (grantResults.length > 0
                        && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                    // Permission was granted.
                    if (ContextCompat.checkSelfPermission(this,
                            Manifest.permission.ACCESS_FINE_LOCATION)
                            == PackageManager.PERMISSION_GRANTED) {

                        if (mGoogleApiClient == null) {
                            buildGoogleApiClient();
                        }
                        mMap.setMyLocationEnabled(true);
                        mMap.getUiSettings().setMyLocationButtonEnabled(false);
                    }

                } else {

                    // Permission denied, Disable the functionality that depends on this permission.
                    Toast.makeText(this, "permission denied", Toast.LENGTH_LONG).show();
                }
                return;
            }

            // other 'case' lines to check for other permissions this app might request.
            //You can add here other case statements according to your requirement.
        }
    }

    private void currentLocation() {

        if (ActivityCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                        == PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {

            try {

                // Acquire a reference to the system Location Manager
                locationManager = (LocationManager) this.getSystemService(Context.LOCATION_SERVICE);

                // Define a listener that responds to location updates
                locationListener = new LocationListener() {
                    public void onLocationChanged(final Location location) {
                        // Called when a new location is found by the network location provider.

                        if (isNetworkAvailable()) {

                            if (location != null) {

                                LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());

                                if (first) {

                                    mMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
                                    mMap.animateCamera(CameraUpdateFactory.zoomTo(15), 800, null);

                                    first = false;
                                }

                                lat = location.getLatitude();
                                lng = location.getLongitude();
                                isLocate = true;

                            } else {

                                Toast.makeText(getApplicationContext(), "اتصال اینترنت خود را بررسی کنید", Toast.LENGTH_LONG).show();
                            }

                        }

                        try {
                            locationManager2.removeUpdates(locationListener2);
                            locationManager2 = null;
                            locationListener2 = null;
                        } catch (Exception e) {}

                        try {
                            locationManager.removeUpdates(locationListener);
                            locationManager = null;
                            locationListener = null;
                        } catch (Exception e) {}
                    }

                    public void onStatusChanged(String provider, int status, Bundle extras) {
                    }

                    public void onProviderEnabled(String provider) {
                    }

                    public void onProviderDisabled(String provider) {
                    }

                };

                //============================================ Set Here Network or GPS Provider =========
                locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, 0, 0, locationListener);


            } catch (Exception e) {
            }
        }
    }

    private void networkCurrentLocation() {

        if (ActivityCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                        == PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {

            try {

                // Acquire a reference to the system Location Manager
                locationManager2 = (LocationManager) this.getSystemService(Context.LOCATION_SERVICE);

                // Define a listener that responds to location updates
                locationListener2 = new LocationListener() {
                    public void onLocationChanged(final Location location) {
                        // Called when a new location is found by the network location provider.

                        if (isNetworkAvailable()) {

                            if (location != null) {

                                LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());

                                if (first) {

                                    mMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
                                    mMap.animateCamera(CameraUpdateFactory.zoomTo(15), 800, null);


                                    first = false;
                                }

                                lat = location.getLatitude();
                                lng = location.getLongitude();
                                isLocate = true;

                            } else {

                                Toast.makeText(getApplicationContext(), "اتصال اینترنت خود را بررسی کنید", Toast.LENGTH_LONG).show();
                            }
                        }

                        try {
                            locationManager2.removeUpdates(locationListener2);
                            locationManager2 = null;
                            locationListener2 = null;
                        } catch (Exception e) {}

                        try {
                            locationManager.removeUpdates(locationListener);
                            locationManager = null;
                            locationListener = null;
                        } catch (Exception e) {}
                    }

                    public void onStatusChanged(String provider, int status, Bundle extras) {
                    }

                    public void onProviderEnabled(String provider) {
                    }

                    public void onProviderDisabled(String provider) {
                    }

                };

                locationManager2.requestLocationUpdates(LocationManager.GPS_PROVIDER, 0, 0, locationListener2);

            } catch (Exception e) {
            }
        }
    }

    private void checker() {

        final LocationManager manager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        if (isNetworkAvailable()) {

            if (isGooglePlayServicesAvailable()) {

                //GPS Check


            } else {

//                CustomToast.ShowToast( "برای استفاده از نقشه نیاز به google play service دارید");
                finish();
            }

        } else {

//            internetWarningDialog();
        }
    }

//    private void internetWarningDialog() {
//
//        final Dialog d = new Dialog(MapsActivity.this);
//        //NO TITLE
//        d.requestWindowFeature(Window.FEATURE_NO_TITLE);
//        d.setContentView(R.layout.internet_dialog);
//
//        //REMOVE BACKGROUND
//        d.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
//        d.setCanceledOnTouchOutside(false);
//
//        MaterialRippleLayout again = (MaterialRippleLayout) d.findViewById(R.id.again_btn);
//
//        ImageView cancel=findViewById(R.id.cancel);
//
//
//        cancel.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                d.dismiss();
//            }
//        });
//
//        again.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                d.dismiss();
//
//                checker();
//            }
//        });
//
//        d.show();
//
//        d.setOnKeyListener(new Dialog.OnKeyListener() {
//
//            @Override
//            public boolean onKey(DialogInterface arg0, int keyCode,
//                                 KeyEvent event) {
//                // TODO Auto-generated method stub
//                if (keyCode == KeyEvent.KEYCODE_BACK) {
//
//                    d.dismiss();
//                    finish();
//                }
//                return true;
//            }
//        });
//    }

    private void searchResult(Double lat, Double lng) {

        LatLng latLng = new LatLng(lat, lng);

        CameraUpdate camUpdate = CameraUpdateFactory.newLatLngZoom(latLng, 16);
        mMap.animateCamera(camUpdate, 1000, null);

        if (lat_pelato!=0 && lng_pelato!=0){
            MarkerOptions markerOptions = new MarkerOptions();
            markerOptions.position(latLng);
            if (!pelato_name.equals("")){
                markerOptions.title(pelato_name);
            }else {
                markerOptions.title("پلاتو");
            }
            BitmapDescriptor icon = BitmapDescriptorFactory.fromResource(R.drawable.ic_360);
            markerOptions.icon(icon);
            mMap.addMarker(markerOptions);

        }

        setAddress(lat, lng);
        setAddress();
    }

    private boolean isNetworkAvailable() {
        ConnectivityManager connectivityManager
                = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    private void goToCurrent() {

        if (!manager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {

            try {
//                displayPromptForEnablingGPS(CurrentLocationMapActivity.this);
//                gpsDialog();
            } catch (Exception e) {
            }
        } else {

            if (isLocate) {
                LatLng latLng = new LatLng(lat, lng);

                CameraUpdate camUpdate = CameraUpdateFactory.newLatLngZoom(latLng, 16);
                mMap.animateCamera(camUpdate, 1000, null);
            }else {
//                mToast.show("در حال پیدا کردن موقعیت مکانی");
            }
        }
    }


    public void setAddress(final double lat, final double log) {

        AsyncTask.execute(() -> {

            try {
                List<Address> addresses = new Geocoder(MapsActivity.this, new Locale("fa")).getFromLocation(lat, log, 1);
                StringBuilder result = new StringBuilder();
                if (addresses.size() > 0) {
                    Address address = addresses.get(0);
                    int maxIndex = address.getMaxAddressLineIndex();
                    for (int x = 0; x <= maxIndex; x++) {
                        result.append(address.getAddressLine(x));
                        //result.append(" , ");
                    }
                }
                String addressStr = result.toString();
                String newAddress2 = addressStr.replace("استان تهران، ", " ");
                String newAddress = newAddress2.replace("، ایران", ".");
                finalAddress = newAddress.replace("استان تهران", " ");
                MapsActivity.this.runOnUiThread(() -> setAddress());

            } catch (IOException ex) {
                finalAddress = "...";
            }

        });
    }

    private void setAddress() {

        if ("".equals(finalAddress)) {

            addressTxt.setText("...");

        } else {

            addressTxt.setText(finalAddress);
        }
    }

//    private void getDeviceImei() {
//
//        mTelephonyManager = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);
//        String deviceid = mTelephonyManager.getDeviceId();
//
//        SharedPreference.getInstance().setIMEI(deviceid);
//    }





    @Override
    protected void onPause() {
        try {
            locationManager2.removeUpdates(locationListener2);
            locationManager2 = null;
            locationListener2 = null;
        } catch (Exception e) {
        }
        try {
            locationManager.removeUpdates(locationListener);
            locationManager = null;
            locationListener = null;

            ha.removeCallbacksAndMessages(null);
        } catch (Exception e) {
        }
        finish();
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        try {
            locationManager2.removeUpdates(locationListener2);
            locationManager2 = null;
            locationListener2 = null;
        } catch (Exception e) {}

        try {
            locationManager.removeUpdates(locationListener);
            locationManager = null;
            locationListener = null;
        } catch (Exception e) {}

        try {
            ha.removeCallbacksAndMessages(null);
        } catch (Exception e) {
        }
        super.onDestroy();
    }

//    private void gpsDialog() {
//
//        final Dialog d = new Dialog(MapsActivity.this);
//        //NO TITLE
//        d.requestWindowFeature(Window.FEATURE_NO_TITLE);
//        d.setContentView(R.layout.gps_warning_dialog);
//
//        //REMOVE BACKGROUND
//        d.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
//        d.setCanceledOnTouchOutside(true);
//        d.setCancelable(true);
//
//        ImageView cancel;
//
//        MaterialRippleLayout again = d.findViewById(R.id.again_btn);
//        cancel = d.findViewById(R.id.cancel);
//
//        again.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                d.dismiss();
//                startActivity(new Intent(android.provider.Settings.ACTION_LOCATION_SOURCE_SETTINGS));
//
//            }
//        });
//
//        cancel.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                d.dismiss();
//            }
//        });
//
//        d.show();
//
//        d.setOnKeyListener(new Dialog.OnKeyListener() {
//
//            @Override
//            public boolean onKey(DialogInterface arg0, int keyCode,
//                                 KeyEvent event) {
//                // TODO Auto-generated method stub
//                if (keyCode == KeyEvent.KEYCODE_BACK) {
//
//                    d.dismiss();
//                }
//                return true;
//            }
//        });
//    }



    //Change status bar color
    void Change_Status_Bar_Color(){
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(Color.parseColor("#ed1b24"));
            window.setNavigationBarColor(Color.parseColor("#17181c"));
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        App.getInstance().setConnectivityListener(this);
    }


    private void CheckBroadcastConnection() {
        boolean isConnected = ConnectivityReceiver.isConnected();
//        dialog_internet_connection(isConnected);
    }

//    private void dialog_internet_connection(boolean isConnected) {
//
//        if (isConnected) {
//            if (dialog_internet_connection!=null && dialog_internet_connection.isShowing()) {
//                dialog_internet_connection.dismiss();
//            }
//        } else {
//            if (dialog_internet_connection!=null && dialog_internet_connection.isShowing()){
//                return;
//            }
//            dialog_internet_connection = new Dialog(MapsActivity.this, R.style.dialog_style);
//            dialog_internet_connection.requestWindowFeature(Window.FEATURE_NO_TITLE);
//            dialog_internet_connection.setContentView(R.layout.internet_dialog);
//
//            //REMOVE BACKGROUND
//            dialog_internet_connection.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
//            dialog_internet_connection.setCanceledOnTouchOutside(false);
//
//            MaterialRippleLayout again = dialog_internet_connection.findViewById(R.id.again_btn);
//            RelativeLayout cancel = dialog_internet_connection.findViewById(R.id.cancel);
//
//
//            cancel.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View view) {
//
//                    dialog_internet_connection.dismiss();
//
//                    new Handler().postDelayed(new Runnable() {
//                        @Override
//                        public void run() {
//                            CheckBroadcastConnection();
//                        }
//                    }, 700);
//                }
//            });
//
//            again.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//
//                    dialog_internet_connection.dismiss();
//
//                    new Handler().postDelayed(new Runnable() {
//                        @Override
//                        public void run() {
//                            CheckBroadcastConnection();
//                        }
//                    }, 700);
//                }
//            });
//
//            dialog_internet_connection.show();
//
//            dialog_internet_connection.setOnKeyListener(new Dialog.OnKeyListener() {
//
//                @Override
//                public boolean onKey(DialogInterface arg0, int keyCode,
//                                     KeyEvent event) {
//                    if (keyCode == KeyEvent.KEYCODE_BACK) {
//
//                        dialog_internet_connection.dismiss();
//                        new Handler().postDelayed(new Runnable() {
//                            @Override
//                            public void run() {
//                                CheckBroadcastConnection();
//                            }
//                        }, 700);
//                    }
//                    return true;
//                }
//            });
//        }
//
//
//    }

    @Override
    public void onNetworkConnectionChanged(boolean isConnected) {
//        dialog_internet_connection(isConnected);
    }
}
