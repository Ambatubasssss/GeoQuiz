package com.example.geoquiz;

public class Question {
    private int textResId;
    private boolean answerTrue;
    private boolean isAnswered;
    private boolean isCheated;

    public Question(int textResId, boolean answerTrue) {
        this.textResId = textResId;
        this.answerTrue = answerTrue;
    }

    public int getTextResId() { return textResId; }
    public boolean isAnswerTrue() { return answerTrue; }

    public boolean isAnswered() { return isAnswered; }
    public void setAnswered(boolean answered) { isAnswered = answered; }

    public boolean isCheated() { return isCheated; }
    public void setCheated(boolean cheated) { isCheated = cheated; }
}
