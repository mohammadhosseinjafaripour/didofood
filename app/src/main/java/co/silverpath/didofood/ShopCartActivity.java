package co.silverpath.didofood;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ShopCartActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shop_cart);
        prepareRecyclerView();
    }

    public void prepareRecyclerView() {
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        List<ShopCartModel> shopCartModels = new ArrayList<>();
        /*temp data*/
        shopCartModels.add(new ShopCartModel("رستوران ملک", "۲۲ اردیبهشت ۱۳۹۸", "۲۲:۴۵", "5"));
        shopCartModels.add(new ShopCartModel("رستوران ملک", "۲۲ اردیبهشت ۱۳۹۸", "۲۲:۴۵", "5"));
        shopCartModels.add(new ShopCartModel("رستوران ملک", "۲۲ اردیبهشت ۱۳۹۸", "۲۲:۴۵", "5"));
        shopCartModels.add(new ShopCartModel("رستوران ملک", "۲۲ اردیبهشت ۱۳۹۸", "۲۲:۴۵", "5"));
        shopCartModels.add(new ShopCartModel("رستوران ملک", "۲۲ اردیبهشت ۱۳۹۸", "۲۲:۴۵", "5"));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ShopCartRecyclerViewAdapter adapter = new ShopCartRecyclerViewAdapter(this, shopCartModels);
        adapter.setClickListener((view, position) -> {

        });
        recyclerView.setAdapter(adapter);

    }

}
