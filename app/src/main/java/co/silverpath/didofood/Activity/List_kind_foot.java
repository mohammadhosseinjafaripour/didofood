package co.silverpath.didofood.Activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.GridView;
import android.widget.Toast;

import co.silverpath.didofood.R;
import java.util.ArrayList;

import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

public class List_kind_foot extends Activity{

    /** Called when the activity is first created. */

    private Grid_view_kind_foot mAdapter;
    private ArrayList<String> listCountry;
    private ArrayList<Integer> listFlag;

    private GridView gridView;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if(true){
            setContentView(R.layout.en_kind_of_food);
        }else {

            setContentView(R.layout.kind_of_food);
        }

        prepareList();

        // prepared arraylist and passed it to the Adapter class
        mAdapter = new Grid_view_kind_foot(this,listCountry, listFlag);

        // Set custom adapter to gridview
        gridView = (GridView) findViewById(R.id.gridView1);
        gridView.setAdapter(mAdapter);

        // Implement On Item click listener
        gridView.setOnItemClickListener(new OnItemClickListener()
        {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position,
                                    long arg3) {
                Toast.makeText(List_kind_foot.this, mAdapter.getItem(position), Toast.LENGTH_SHORT).show();
            }
        });

    }

    public void prepareList()
    {
        listCountry = new ArrayList<String>();

        listCountry.add("یتزا");
        listCountry.add("سلامت");
        listCountry.add("رژیمی");
        listCountry.add("یتزا");
        listCountry.add("سلامت");
        listCountry.add("رژیمی");
        listCountry.add("یتزا");
        listCountry.add("سلامت");
        listCountry.add("رژیمی");

        listFlag = new ArrayList<Integer>();
        listFlag.add(R.drawable.ic_bell);
        listFlag.add(R.drawable.ic_bell);
        listFlag.add(R.drawable.ic_bell);
        listFlag.add(R.drawable.ic_bell);
        listFlag.add(R.drawable.ic_bell);
        listFlag.add(R.drawable.ic_bell);
        listFlag.add(R.drawable.ic_bell);
        listFlag.add(R.drawable.ic_bell);
        listFlag.add(R.drawable.ic_bell);
//        listFlag.add(R.drawable.ic_bell);
//        listFlag.add(R.drawable.ic_bell);
//        listFlag.add(R.drawable.netherlands);
//        listFlag.add(R.drawable.portugal);
//        listFlag.add(R.drawable.russia);
//        listFlag.add(R.drawable.saudi_arabia);
//        listFlag.add(R.drawable.spain);
//        listFlag.add(R.drawable.turkey);
//        listFlag.add(R.drawable.united_kingdom);
//        listFlag.add(R.drawable.united_states);
    }
}
