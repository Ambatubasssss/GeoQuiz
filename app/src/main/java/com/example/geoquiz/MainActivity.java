package com.example.geoquiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TextView questionNumberText;
    private TextView questionTextView;
    private Button trueButton;
    private Button falseButton;
    private Button cheatButton;
    private Button previousButton;
    private Button nextButton;

    private Question[] questionBank = new Question[] {
        new Question(R.string.question1, true),
        new Question(R.string.question2, false),
        new Question(R.string.question3, true),
        new Question(R.string.question4, true),
        new Question(R.string.question5, false)
    };

    private int currentIndex = 0;
    private int correctAnswers = 0;
    private int totalAnswered = 0;

    private static final String KEY_INDEX = "index";
    private static final String KEY_ANSWERED = "answered";
    private static final String KEY_CHEATED = "cheated";
    private static final String KEY_CORRECT = "correct";
    private static final String KEY_TOTAL = "total";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        questionNumberText = findViewById(R.id.question_number_text);
        questionTextView = findViewById(R.id.question_text_view);
        trueButton = findViewById(R.id.true_button);
        falseButton = findViewById(R.id.false_button);
        cheatButton = findViewById(R.id.cheat_button);
        previousButton = findViewById(R.id.previous_button);
        nextButton = findViewById(R.id.next_button);

        if (savedInstanceState != null) {
            currentIndex = savedInstanceState.getInt(KEY_INDEX, 0);
            totalAnswered = savedInstanceState.getInt(KEY_TOTAL, 0);
            correctAnswers = savedInstanceState.getInt(KEY_CORRECT, 0);
            
            boolean[] answeredStates = savedInstanceState.getBooleanArray(KEY_ANSWERED);
            if (answeredStates != null) {
                for (int i = 0; i < questionBank.length && i < answeredStates.length; i++) {
                    questionBank[i].setAnswered(answeredStates[i]);
                }
            }

            boolean[] cheatedStates = savedInstanceState.getBooleanArray(KEY_CHEATED);
            if (cheatedStates != null) {
                for (int i = 0; i < questionBank.length && i < cheatedStates.length; i++) {
                    questionBank[i].setCheated(cheatedStates[i]);
                }
            }
        } else {
            resetQuiz();
        }

        trueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer(true);
            }
        });

        falseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer(false);
            }
        });

        cheatButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showCheatSheet();
            }
        });

        previousButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentIndex > 0) {
                    currentIndex = (currentIndex - 1) % questionBank.length;
                    updateQuestion();
                }
            }
        });

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentIndex = (currentIndex + 1) % questionBank.length;
                updateQuestion();
            }
        });

        updateQuestion();
    }

    @Override
    public void onSaveInstanceState(Bundle savedInstanceState) {
        super.onSaveInstanceState(savedInstanceState);
        savedInstanceState.putInt(KEY_INDEX, currentIndex);
        savedInstanceState.putInt(KEY_TOTAL, totalAnswered);
        savedInstanceState.putInt(KEY_CORRECT, correctAnswers);
        
        boolean[] answeredStates = new boolean[questionBank.length];
        boolean[] cheatedStates = new boolean[questionBank.length];
        for (int i = 0; i < questionBank.length; i++) {
            answeredStates[i] = questionBank[i].isAnswered();
            cheatedStates[i] = questionBank[i].isCheated();
        }
        savedInstanceState.putBooleanArray(KEY_ANSWERED, answeredStates);
        savedInstanceState.putBooleanArray(KEY_CHEATED, cheatedStates);
    }

    private void updateQuestion() {
        questionNumberText.setText("Question " + (currentIndex + 1) + " of " + questionBank.length);
        int question = questionBank[currentIndex].getTextResId();
        questionTextView.setText(question);
        
        if (questionBank[currentIndex].isAnswered()) {
            trueButton.setEnabled(false);
            falseButton.setEnabled(false);
        } else {
            trueButton.setEnabled(true);
            falseButton.setEnabled(true);
        }
    }

    private void checkAnswer(boolean userPressedTrue) {
        if (questionBank[currentIndex].isAnswered()) {
            return;
        }

        boolean answerIsTrue = questionBank[currentIndex].isAnswerTrue();
        questionBank[currentIndex].setAnswered(true);
        totalAnswered++;

        if (userPressedTrue == answerIsTrue && !questionBank[currentIndex].isCheated()) {
            correctAnswers++;
        }

        if (questionBank[currentIndex].isCheated()) {
            Toast.makeText(this, "Don't Cheat Jovener!", Toast.LENGTH_LONG).show();
        }

        trueButton.setEnabled(false);
        falseButton.setEnabled(false);

        if (totalAnswered == questionBank.length) {
            showResults();
        }
    }

    private void showCheatSheet() {
        if (questionBank[currentIndex].isAnswered()) {
            Toast.makeText(this, "Don't Cheat Jovener!", Toast.LENGTH_LONG).show();
            return;
        }
        
        Intent intent = new Intent(MainActivity.this, CheatSheetActivity.class);
        intent.putExtra("question_index", currentIndex);
        intent.putExtra("question_text_res_id", questionBank[currentIndex].getTextResId());
        intent.putExtra("answer_true", questionBank[currentIndex].isAnswerTrue());
        startActivity(intent);
        questionBank[currentIndex].setCheated(true);
    }

    private void showResults() {
        double percentage = (double) correctAnswers / questionBank.length * 100;
        
        Intent intent = new Intent(MainActivity.this, ResultsActivity.class);
        intent.putExtra("correct_answers", correctAnswers);
        intent.putExtra("total_questions", questionBank.length);
        intent.putExtra("percentage", percentage);
        startActivity(intent);
        
        finish();
    }

    private void resetQuiz() {
        for (Question question : questionBank) {
            question.setAnswered(false);
            question.setCheated(false);
        }
        currentIndex = 0;
        correctAnswers = 0;
        totalAnswered = 0;
        updateQuestion();
    }
}
