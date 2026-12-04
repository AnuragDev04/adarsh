package com.worldplanetesolution.aadarshcabuser.model;

public class Question {

    private String question;
    private String[] choice = new String[3];
    private String answer;
    private int image;

    public Question() {

    }

    public Question(String question, String[] choice, String answer) {
        this.question = question;
        this.choice[0] = choice[0];
        this.choice[1] = choice[1];
        this.choice[2] = choice[2];
        this.answer = answer;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getChoice(int i) {
        return choice[i];
    }

    public void setChoice(int i,String choice) {
        this.choice[i] = choice;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }
}
