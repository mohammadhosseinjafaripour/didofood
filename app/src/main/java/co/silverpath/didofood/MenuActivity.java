package co.silverpath.didofood;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

import com.psoffritti.slidingpanel.SlidingPanel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MenuActivity extends AppCompatActivity {

    ImageView menu, threedot;
    ViewGroup _root;
    SlidingPanel slidingPanel;
    View sliding_view;
    CardView menu_card;

    int last_pos = -1;
    TextView[] tv = new TextView[2];
    ImageView[] img = new ImageView[2];
    int current_position = -1;

    TextView title_home, title_360, title_category;
    ImageView icon_home, icon_360, icon_category;
    LinearLayout linear_category, linear_home, linear_360;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }

    /*list*/

    private ExpandableListView expandableListView;

    private ExpandableListViewAdapter expandableListViewAdapter;

    private List<String> listDataGroup;

    private HashMap<String, List<ExpandableChildModel>> listDataChild;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        find();
        TransparentCircle customView1 = new TransparentCircle(getApplicationContext());

        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 150);
        params.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM);

        customView1.setLayoutParams(params);

        _root.addView(customView1);

        menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                slidingPanel.setVisibility(View.VISIBLE);
                slidingPanel.toggle();
            }
        });
        slidingPanel.setSlideDuration(500);
        slidingPanel.slideTo(slidingPanel.getState());
        bringTofront();

        initViews();

        // initializing the listeners
        initListeners();

        // initializing the objects
        initObjects();

        // preparing list data
        initListData();


        expandableListView.setOnTouchListener((v, event) -> {
            int action = event.getAction();
            switch (action) {
                case MotionEvent.ACTION_DOWN:
                    // Disallow ScrollView to intercept touch events.
                    v.getParent().requestDisallowInterceptTouchEvent(true);
                    break;

                case MotionEvent.ACTION_UP:
                    // Allow ScrollView to intercept touch events.
                    v.getParent().requestDisallowInterceptTouchEvent(false);
                    break;
            }

            // Handle ListView touch events.
            v.onTouchEvent(event);
            return true;
        });


        lister();


    }

    public void find() {
        menu = findViewById(R.id.menu);
        threedot = findViewById(R.id.threedot);
        _root = findViewById(R.id.linear);
        slidingPanel = findViewById(R.id.sliding_panel);
        sliding_view = findViewById(R.id.sliding_view);
        menu_card = findViewById(R.id.img);


        /*title_home = findViewById(R.id.title_home);
        title_360 = findViewById(R.id.title_360);
        title_category = findViewById(R.id.title_category);
        icon_home = findViewById(R.id.icon_home);
        icon_360 = findViewById(R.id.icon_360);
        icon_category = findViewById(R.id.icon_category);

        linear_category = findViewById(R.id.linear_category);
        linear_home = findViewById(R.id.linear_home);
        linear_360 = findViewById(R.id.linear_360);*/

    }

    public void bringTofront() {
        menu.bringToFront();
        threedot.bringToFront();
        menu_card.bringToFront();
    }


    /**
     * method to initialize the views
     */
    private void initViews() {

        expandableListView = findViewById(R.id.expandableListView);
        expandableListView.setChildDivider(getResources().getDrawable(R.color.transparent));
        expandableListView.setDivider(getResources().getDrawable(R.color.transparent));
        expandableListView.setDividerHeight(2);


    }

    private void initListeners() {

        expandableListView.setOnChildClickListener(new ExpandableListView.OnChildClickListener() {

            @Override
            public boolean onChildClick(ExpandableListView parent, View v,
                                        int groupPosition, int childPosition, long id) {
                Toast.makeText(
                        getApplicationContext(),
                        listDataGroup.get(groupPosition)
                                + " : "
                                + listDataChild.get(
                                listDataGroup.get(groupPosition)).get(
                                childPosition), Toast.LENGTH_SHORT)
                        .show();
                return false;
            }
        });

        /*expandableListView.setOnGroupExpandListener(new ExpandableListView.OnGroupExpandListener() {

            @Override
            public void onGroupExpand(int groupPosition) {

                Toast.makeText(getApplicationContext(),
                        listDataGroup.get(groupPosition) + " " + getString(R.string.text_collapsed),
                        Toast.LENGTH_SHORT).show();
            }
        });*/

        final int[] prevExpandPosition = {-1};
        expandableListView.setOnGroupExpandListener(new ExpandableListView.OnGroupExpandListener() {
            @Override
            public void onGroupExpand(int groupPosition) {
                if (prevExpandPosition[0] >= 0 && prevExpandPosition[0] != groupPosition) {
                    expandableListView.collapseGroup(prevExpandPosition[0]);
                }
                prevExpandPosition[0] = groupPosition;
            }
        });

        expandableListView.setOnGroupClickListener(new ExpandableListView.OnGroupClickListener() {
            @Override
            public boolean onGroupClick(ExpandableListView parent, View v, int groupPosition, long id) {

                tv[groupPosition] = v.findViewById(R.id.textViewGroup);
                img[groupPosition] = v.findViewById(R.id.image);

                title_home.setTextColor(getResources().getColor(R.color.gray));
                title_360.setTextColor(getResources().getColor(R.color.gray));
                title_category.setTextColor(getResources().getColor(R.color.gray));
                icon_home.setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
                icon_360.setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
                icon_category.setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);

                if (last_pos == -1) {
                    tv[groupPosition] = v.findViewById(R.id.textViewGroup);
                    img[groupPosition] = v.findViewById(R.id.image);
                    last_pos = groupPosition;
                    tv[groupPosition].setTextColor(getResources().getColor(R.color.yellow));
                    img[groupPosition].setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.yellow), android.graphics.PorterDuff.Mode.SRC_IN);
                } else {
                    tv[groupPosition].setTextColor(getResources().getColor(R.color.gray));
                    img[groupPosition].setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
                    last_pos = -1;
                }

                if (last_pos != 0 && (tv[1] != null || tv[0] != null)) {
                    if (groupPosition == 0) {
                        if (tv[1] != null) {
                            tv[1].setTextColor(getResources().getColor(R.color.gray));
                            img[1].setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
                        }
                        if (tv[0] != null) {
                            tv[0].setTextColor(getResources().getColor(R.color.yellow));
                            img[0].setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.yellow), android.graphics.PorterDuff.Mode.SRC_IN);
                        }

                    } else {
                        if (tv[0] != null) {
                            tv[0].setTextColor(getResources().getColor(R.color.gray));
                            img[0].setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
                        }
                        if (tv[1] != null) {
                            tv[1].setTextColor(getResources().getColor(R.color.yellow));
                            img[1].setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.yellow), android.graphics.PorterDuff.Mode.SRC_IN);
                        }
                    }
                }

                Toast.makeText(MenuActivity.this, "ok", Toast.LENGTH_SHORT).show();
                return false;
            }
        });

        // ExpandableListView Group collapsed listener
        expandableListView.setOnGroupCollapseListener(new ExpandableListView.OnGroupCollapseListener() {

            @Override
            public void onGroupCollapse(int groupPosition) {
                Toast.makeText(getApplicationContext(),
                        listDataGroup.get(groupPosition) + " " + getString(R.string.text_collapsed),
                        Toast.LENGTH_SHORT).show();

            }
        });

    }

    /**
     * method to initialize the objects
     */
    private void initObjects() {

        // initializing the list of groups
        listDataGroup = new ArrayList<>();

        // initializing the list of child
        listDataChild = new HashMap<>();

        // initializing the adapter object
        List<Integer> integers = new ArrayList<>();

        integers.add(R.drawable.ic_table);
        integers.add(R.drawable.ic_bag);
        expandableListViewAdapter = new ExpandableListViewAdapter(this, listDataGroup, listDataChild, integers);

        // setting list adapter
        expandableListView.setAdapter(expandableListViewAdapter);

    }

    private void initListData() {


        // Adding group data

        listDataGroup.add("رزرو میز");
        listDataGroup.add("سفارش");

        // array of strings
        String[] array;

        // list of alcohol
        List<ExpandableChildModel> alcoholList = new ArrayList<>();
        array = getResources().getStringArray(R.array.string_array_alcohol);
        int i = 0;
        for (String item : array) {
            alcoholList.add(new ExpandableChildModel(item, "" + i));
            i++;
        }

        // list of coffee
        List<ExpandableChildModel> coffeeList = new ArrayList<>();
        array = getResources().getStringArray(R.array.string_array_coffee);
        int f = 0;
        for (String item : array) {
            coffeeList.add(new ExpandableChildModel(item, "" + f));
            f++;
        }


        // Adding child data
        listDataChild.put(listDataGroup.get(0), alcoholList);
        listDataChild.put(listDataGroup.get(1), coffeeList);


        // notify the adapter
        expandableListViewAdapter.notifyDataSetChanged();
    }

    public void lister() {
        linear_home.setOnClickListener(v -> {
            title_home.setTextColor(getResources().getColor(R.color.yellow));
            title_360.setTextColor(getResources().getColor(R.color.gray));
            title_category.setTextColor(getResources().getColor(R.color.gray));
            icon_home.setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.yellow), android.graphics.PorterDuff.Mode.SRC_IN);
            icon_360.setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
            icon_category.setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);

            if (tv[0] != null) {
                tv[0].setTextColor(getResources().getColor(R.color.gray));
                img[0].setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
            }

            if (tv[1] != null) {
                tv[1].setTextColor(getResources().getColor(R.color.gray));
                img[1].setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
            }
        });
        linear_360.setOnClickListener(v -> {
            title_home.setTextColor(getResources().getColor(R.color.gray));
            title_360.setTextColor(getResources().getColor(R.color.yellow));
            title_category.setTextColor(getResources().getColor(R.color.gray));
            icon_home.setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
            icon_360.setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.yellow), android.graphics.PorterDuff.Mode.SRC_IN);
            icon_category.setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);

            if (tv[0] != null) {
                tv[0].setTextColor(getResources().getColor(R.color.gray));
                img[0].setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
            }

            if (tv[1] != null) {
                tv[1].setTextColor(getResources().getColor(R.color.gray));
                img[1].setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
            }
        });
        linear_category.setOnClickListener(v -> {
            title_home.setTextColor(getResources().getColor(R.color.gray));
            title_360.setTextColor(getResources().getColor(R.color.gray));
            title_category.setTextColor(getResources().getColor(R.color.yellow));
            icon_home.setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
            icon_360.setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
            icon_category.setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.yellow), android.graphics.PorterDuff.Mode.SRC_IN);

            if (tv[0] != null) {
                tv[0].setTextColor(getResources().getColor(R.color.gray));
                img[0].setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
            }

            if (tv[1] != null) {
                tv[1].setTextColor(getResources().getColor(R.color.gray));
                img[1].setColorFilter(ContextCompat.getColor(MenuActivity.this, R.color.gray), android.graphics.PorterDuff.Mode.SRC_IN);
            }
        });
    }


}
