package co.silverpath.didofood.Activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.GridView;
import android.widget.Toast;

import co.silverpath.didofood.R;

import java.util.ArrayList;
import java.util.List;

import co.silverpath.didofood.api.models.result.GetCustomerProfileInfoResult;
import co.silverpath.didofood.api.models.result.KindOfFood;
import co.silverpath.didofood.api.services.IApiResult;
import co.silverpath.didofood.api.services.didofoodCategoryService;
import co.silverpath.didofood.api.services.didofoodCustomersService;
import retrofit2.Call;
import retrofit2.Response;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

public class List_kind_foot extends Activity {

    /**
     * Called when the activity is first created.
     */

    private Grid_view_kind_foot mAdapter;
    private ArrayList<String> title;
    private ArrayList<String> url;

    private GridView gridView;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.kind_of_food);
        gridView = findViewById(R.id.gridView1);

        getProfileData();


        gridView.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position,
                                    long arg3) {
                Toast.makeText(List_kind_foot.this, mAdapter.getItem(position), Toast.LENGTH_SHORT).show();
            }
        });

    }

    //متدی جهت گرفتن اطلاعات پروفایل
    private void getProfileData() {
//        spLoader();
        new didofoodCategoryService(this).getkindoffood(new IApiResult<List<KindOfFood>>() {
            @Override
            public void onResponse(Call<List<KindOfFood>> call, Response<List<KindOfFood>> response, boolean Successfull) {
                if (Successfull) {
//                    spLoader.dismiss();


                    Log.i("getDocsCategoriesList", "yes");
                    List<KindOfFood> kindOfFoods = response.body();
                    // prepared arraylist and passed it to the Adapter class
                    ArrayList<String> title = new ArrayList<>();
                    ArrayList<String> url = new ArrayList<>();
                    for (int i = 0; i < kindOfFoods.size(); i++) {
                        if (kindOfFoods.get(i).getIconUrl().length() != 0) {
                            title.add(kindOfFoods.get(i).getTitle());
                            url.add(kindOfFoods.get(i).getIconUrl());
                        }
                    }

                    mAdapter = new Grid_view_kind_foot(List_kind_foot.this, title, url);

                    // Set custom adapter to gridview
                    gridView.setAdapter(mAdapter);

                } else {
                    Log.i("getDocsCategoriesList", "no1");
//                    spLoader.dismiss();
                }
            }

            @Override
            public void onFailure() {
//                spLoader.dismiss();
                Log.i("getDocsCategoriesList", "no2");
            }

            @Override
            public void unableToConnection() {
//                spLoader.dismiss();
                Log.i("getDocsCategoriesList", "no3");
            }
        });
    }
}
