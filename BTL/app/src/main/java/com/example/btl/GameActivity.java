package com.example.btl;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.List;

/**
 * Màn hình chơi game.
 * Mỗi câu có 15 giây. Đúng được 10 điểm, sai hoặc hết giờ được 0 điểm.
 */
public class GameActivity extends AppCompatActivity {

    // Tên các dữ liệu truyền giữa các màn hình
    public static final String EXTRA_NAME = "name";
    public static final String EXTRA_MODE = "mode";
    public static final String EXTRA_SCORE = "score";
    public static final String EXTRA_CORRECT = "correct";
    public static final String EXTRA_TOTAL = "total";

    private static final int SECONDS_PER_QUESTION = 15;
    private static final int POINTS_PER_CORRECT = 10;

    private TextView tvProgress, tvScore, tvTimer, tvPicture, tvQuestion;
    private final Button[] answerButtons = new Button[4];

    private String playerName;
    private String mode;
    private List<Question> questions;
    private int currentIndex = 0;   // đang ở câu thứ mấy (bắt đầu từ 0)
    private int score = 0;
    private int correctCount = 0;

    private CountDownTimer timer;
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        tvProgress = findViewById(R.id.tvProgress);
        tvScore = findViewById(R.id.tvScore);
        tvTimer = findViewById(R.id.tvTimer);
        tvPicture = findViewById(R.id.tvPicture);
        tvQuestion = findViewById(R.id.tvQuestion);
        answerButtons[0] = findViewById(R.id.btnAnswer1);
        answerButtons[1] = findViewById(R.id.btnAnswer2);
        answerButtons[2] = findViewById(R.id.btnAnswer3);
        answerButtons[3] = findViewById(R.id.btnAnswer4);

        playerName = getIntent().getStringExtra(EXTRA_NAME);
        mode = getIntent().getStringExtra(EXTRA_MODE);
        questions = QuestionBank.getQuestions(mode);

        // Chế độ đố chữ không cần ô hình
        if (QuestionBank.MODE_TEXT.equals(mode)) {
            tvPicture.setVisibility(View.GONE);
        }

        for (Button button : answerButtons) {
            button.setOnClickListener(v -> checkAnswer((Button) v));
        }

        showQuestion();
    }

    /** Hiện câu hỏi hiện tại lên màn hình. */
    private void showQuestion() {
        Question q = questions.get(currentIndex);

        tvProgress.setText("Câu " + (currentIndex + 1) + "/" + questions.size());
        tvScore.setText("Điểm: " + score);
        tvPicture.setText(q.getPicture());
        tvQuestion.setText(q.getContent());

        for (int i = 0; i < 4; i++) {
            answerButtons[i].setText(q.getOptions().get(i));
            answerButtons[i].setEnabled(true);
            setButtonColor(answerButtons[i], R.color.primary);
        }

        startTimer();
    }

    /** Đếm ngược 15 giây. Hết giờ thì tính là trả lời sai. */
    private void startTimer() {
        if (timer != null) {
            timer.cancel();
        }
        timer = new CountDownTimer(SECONDS_PER_QUESTION * 1000L, 1000) {
            @Override
            public void onTick(long millisLeft) {
                long secondsLeft = (millisLeft + 999) / 1000; // làm tròn lên
                tvTimer.setText("⏱ " + secondsLeft + "s");
            }

            @Override
            public void onFinish() {
                tvTimer.setText("Hết giờ!");
                checkAnswer(null); // null = người chơi không chọn gì
            }
        }.start();
    }

    /**
     * Kiểm tra đáp án.
     * @param chosen nút người chơi bấm, hoặc null nếu hết giờ.
     */
    private void checkAnswer(Button chosen) {
        timer.cancel();
        Question q = questions.get(currentIndex);

        // Khóa 4 nút để không bấm thêm lần nữa (tránh cộng điểm 2 lần)
        // và tô xanh đáp án đúng
        for (Button button : answerButtons) {
            button.setEnabled(false);
            if (q.isCorrect(button.getText().toString())) {
                setButtonColor(button, R.color.correct);
            }
        }

        if (chosen != null) {
            if (q.isCorrect(chosen.getText().toString())) {
                score += POINTS_PER_CORRECT;
                correctCount++;
            } else {
                setButtonColor(chosen, R.color.wrong); // tô đỏ đáp án chọn sai
            }
        }

        tvScore.setText("Điểm: " + score);

        // Chờ 1 giây cho người chơi xem kết quả rồi sang câu tiếp
        handler.postDelayed(this::nextQuestion, 1000);
    }

    private void nextQuestion() {
        currentIndex++;
        if (currentIndex < questions.size()) {
            showQuestion();
        } else {
            finishGame();
        }
    }

    /** Hết câu hỏi: lưu điểm rồi chuyển sang màn hình kết quả. */
    private void finishGame() {
        DatabaseHelper db = new DatabaseHelper(this);
        db.saveScore(playerName, mode, score);

        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra(EXTRA_NAME, playerName);
        intent.putExtra(EXTRA_MODE, mode);
        intent.putExtra(EXTRA_SCORE, score);
        intent.putExtra(EXTRA_CORRECT, correctCount);
        intent.putExtra(EXTRA_TOTAL, questions.size());
        startActivity(intent);
        finish(); // đóng màn hình game, bấm Back sẽ không quay lại đây
    }

    private void setButtonColor(Button button, int colorRes) {
        int color = ContextCompat.getColor(this, colorRes);
        button.setBackgroundTintList(ColorStateList.valueOf(color));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Thoát giữa chừng thì dừng đồng hồ, tránh chạy ngầm
        if (timer != null) {
            timer.cancel();
        }
        handler.removeCallbacksAndMessages(null);
    }
}
