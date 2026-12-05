package com.example.btl;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

/**
 * Màn hình bảng xếp hạng: 5 người chơi điểm cao nhất.
 */
public class Top5Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_top5);

        ListView lvTop5 = findViewById(R.id.lvTop5);
        TextView tvEmpty = findViewById(R.id.tvEmpty);
        Button btnBack = findViewById(R.id.btnBack);

        DatabaseHelper db = new DatabaseHelper(this);
        List<String> top5 = db.getTop5();

        // ArrayAdapter: đưa danh sách chuỗi vào ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, R.layout.item_top5, top5);
        lvTop5.setAdapter(adapter);
        lvTop5.setEmptyView(tvEmpty); // chưa ai chơi thì hiện dòng thông báo

        btnBack.setOnClickListener(v -> finish());
    }
}
