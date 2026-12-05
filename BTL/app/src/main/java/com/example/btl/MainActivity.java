package com.example.btl;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Màn hình chính: nhập tên, chọn chế độ chơi, xem Top 5.
 */
public class MainActivity extends AppCompatActivity {

    private EditText edtName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        Button btnPlayText = findViewById(R.id.btnPlayText);
        Button btnPlayPicture = findViewById(R.id.btnPlayPicture);
        Button btnTop5 = findViewById(R.id.btnTop5);

        btnPlayText.setOnClickListener(v -> startGame(QuestionBank.MODE_TEXT));
        btnPlayPicture.setOnClickListener(v -> startGame(QuestionBank.MODE_PICTURE));
        btnTop5.setOnClickListener(v -> startActivity(new Intent(this, Top5Activity.class)));
    }

    private void startGame(String mode) {
        String name = edtName.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Bạn hãy nhập tên trước khi chơi", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(this, GameActivity.class);
        intent.putExtra(GameActivity.EXTRA_NAME, name);
        intent.putExtra(GameActivity.EXTRA_MODE, mode);
        startActivity(intent);
    }
}
