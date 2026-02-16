package com.example.geoquiz;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CheatSheetActivity extends AppCompatActivity {
    private TextView cheatQuestionTextView;
    private TextView cheatAnswerTextView;
    private Button showAnswerButton;

    private static final String KEY_ANSWER_SHOWN = "answer_shown";
    private boolean isAnswerShown = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cheat_sheet);

        int questionIndex = getIntent().getIntExtra("question_index", 0);
        int questionTextResId = getIntent().getIntExtra("question_text_res_id", 0);
        boolean answerTrue = getIntent().getBooleanExtra("answer_true", false);

        String questionText = questionTextResId != 0 ? getString(questionTextResId) : "";

        cheatQuestionTextView = findViewById(R.id.cheat_question_text);
        cheatAnswerTextView = findViewById(R.id.cheat_answer_text);
        showAnswerButton = findViewById(R.id.show_answer_button);

        cheatQuestionTextView.setText("Question " + (questionIndex + 1) + ":\n" + questionText);

        if (savedInstanceState != null) {
            isAnswerShown = savedInstanceState.getBoolean(KEY_ANSWER_SHOWN, false);
        }

        if (isAnswerShown) {
            cheatAnswerTextView.setText("Answer: " + (answerTrue ? "TRUE" : "FALSE"));
            cheatAnswerTextView.setVisibility(View.VISIBLE);
            showAnswerButton.setEnabled(false);
        }

        showAnswerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cheatAnswerTextView.setText("Answer: " + (answerTrue ? "TRUE" : "FALSE"));
                cheatAnswerTextView.setVisibility(View.VISIBLE);
                showAnswerButton.setEnabled(false);
                isAnswerShown = true;
            }
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean(KEY_ANSWER_SHOWN, isAnswerShown);
    }
}
