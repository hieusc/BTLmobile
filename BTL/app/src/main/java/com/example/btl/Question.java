package com.example.btl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Một câu hỏi trong game.
 * - picture: hình (dùng emoji) cho chế độ đuổi hình bắt chữ. Chế độ đố chữ thì để "".
 * - content: nội dung câu hỏi.
 * - answer: đáp án đúng.
 * - options: 4 đáp án (1 đúng + 3 sai), đã được xáo trộn vị trí.
 */
public class Question {

    private final String picture;
    private final String content;
    private final String answer;
    private final List<String> options = new ArrayList<>();

    public Question(String picture, String content, String answer,
                    String wrong1, String wrong2, String wrong3) {
        this.picture = picture;
        this.content = content;
        this.answer = answer;

        options.add(answer);
        options.add(wrong1);
        options.add(wrong2);
        options.add(wrong3);
        Collections.shuffle(options); // đổi chỗ để đáp án đúng không luôn ở nút A
    }

    public String getPicture() {
        return picture;
    }

    public String getContent() {
        return content;
    }

    public String getAnswer() {
        return answer;
    }

    public List<String> getOptions() {
        return options;
    }

    public boolean isCorrect(String choice) {
        return answer.equals(choice);
    }
}
