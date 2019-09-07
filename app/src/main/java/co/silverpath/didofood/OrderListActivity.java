package co.silverpath.didofood;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

public class OrderListActivity extends AppCompatActivity {

    Button new_order, old_order, call_btn, late_btn;
    RecyclerView old_order_recycler_view;
    CardView new_order_card;
    ImageView back_img;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_list);
        find();
        Listener();
    }


    public void Listener() {
        back_img.setOnClickListener(v -> {
            finish();
        });

        old_order.setOnClickListener(v -> {
            old_order.setBackgroundResource(R.drawable.circle_btn_reserve);
            new_order.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            old_order.setEnabled(false);
            new_order.setEnabled(true);
            old_order_recycler_view.setVisibility(View.VISIBLE);
            new_order_card.setVisibility(View.GONE);
        });
        new_order.setOnClickListener(v -> {
            new_order.setBackgroundResource(R.drawable.circle_btn_reserve);
            old_order.setBackgroundResource(R.drawable.circle_btn_reserve_gray);
            old_order.setEnabled(true);
            new_order.setEnabled(false);
            new_order_card.setVisibility(View.VISIBLE);
            old_order_recycler_view.setVisibility(View.GONE);

        });
    }

    public void find() {
        back_img = findViewById(R.id.back_img);
        new_order = findViewById(R.id.new_order);
        old_order = findViewById(R.id.old_order);
        old_order_recycler_view = findViewById(R.id.old_order_recycler_view);
        new_order_card = findViewById(R.id.new_order_card);
        call_btn = findViewById(R.id.call_btn);
        late_btn = findViewById(R.id.late_btn);

    }
}
