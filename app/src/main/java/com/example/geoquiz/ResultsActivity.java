package com.example.geoquiz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultsActivity extends AppCompatActivity {
    private TextView resultsTextView;
    private TextView scoreTextView;
    private Button newQuizButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results);

        resultsTextView = findViewById(R.id.results_text);
        scoreTextView = findViewById(R.id.score_text);
        newQuizButton = findViewById(R.id.new_quiz_button);

        int correctAnswers = getIntent().getIntExtra("correct_answers", 0);
        int totalQuestions = getIntent().getIntExtra("total_questions", 5);
        double percentage = getIntent().getDoubleExtra("percentage", 0.0);

        resultsTextView.setText("Quiz Results!\n\nCorrect: " + correctAnswers + "/" + totalQuestions);
        scoreTextView.setText("Score: " + String.format("%.1f", percentage) + "%");

        newQuizButton.setOnClickListener(v -> {
            Intent intent = new Intent(ResultsActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }
}
