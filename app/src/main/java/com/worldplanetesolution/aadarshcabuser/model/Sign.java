package com.worldplanetesolution.aadarshcabuser.model;

public class Sign {
    private String question;
    private  String image;
    private String answer;

    public Sign(String question, String image, String answer) {
        this.question = question;
        this.image = image;
        this.answer = answer;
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
}


