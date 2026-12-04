package com.worldplanetesolution.aadarshcabuser.model;

import org.json.JSONArray;

public class QuizModel {
    private String questionimage_path;
    private String question, image, answer;
    private JSONArray option;
    private int mScore;

    public QuizModel(String questionimage_path, String question, String image, String answer, JSONArray option, int mScore) {
        this.questionimage_path = questionimage_path;
        this.question = question;
        this.image = image;
        this.answer = answer;
        this.option = option;
        this.mScore = mScore;
    }


    public QuizModel(int mScore) {
        this.mScore = mScore;
    }


    public int getmScore() {
        return mScore;
    }

    public void setmScore(int mScore) {
        this.mScore = mScore;
    }

    public String getQuestionimage_path() {
        return questionimage_path;
    }

    public void setQuestionimage_path(String questionimage_path) {
        this.questionimage_path = questionimage_path;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public JSONArray getOption() {
        return option;
    }

    public void setOption(JSONArray option) {
        this.option = option;
    }
}
