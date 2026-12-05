package com.example.btl;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Màn hình kết quả sau khi chơi xong.
 */
public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // Nhận dữ liệu từ GameActivity
        String name = getIntent().getStringExtra(GameActivity.EXTRA_NAME);
        String mode = getIntent().getStringExtra(GameActivity.EXTRA_MODE);
        int score = getIntent().getIntExtra(GameActivity.EXTRA_SCORE, 0);
        int correct = getIntent().getIntExtra(GameActivity.EXTRA_CORRECT, 0);
        int total = getIntent().getIntExtra(GameActivity.EXTRA_TOTAL, 0);

        TextView tvPlayer = findViewById(R.id.tvPlayer);
        TextView tvFinalScore = findViewById(R.id.tvFinalScore);
        TextView tvCorrect = findViewById(R.id.tvCorrect);
        Button btnPlayAgain = findViewById(R.id.btnPlayAgain);
        Button btnViewTop5 = findViewById(R.id.btnViewTop5);
        Button btnHome = findViewById(R.id.btnHome);

        tvPlayer.setText("Người chơi: " + name);
        tvFinalScore.setText(score + " điểm");
        tvCorrect.setText("Trả lời đúng " + correct + "/" + total + " câu");

        // Chơi lại: cùng tên, cùng chế độ
        btnPlayAgain.setOnClickListener(v -> {
            Intent intent = new Intent(this, GameActivity.class);
            intent.putExtra(GameActivity.EXTRA_NAME, name);
            intent.putExtra(GameActivity.EXTRA_MODE, mode);
            startActivity(intent);
            finish();
        });

        btnViewTop5.setOnClickListener(v -> startActivity(new Intent(this, Top5Activity.class)));

        btnHome.setOnClickListener(v -> finish()); // quay về MainActivity
    }
}
