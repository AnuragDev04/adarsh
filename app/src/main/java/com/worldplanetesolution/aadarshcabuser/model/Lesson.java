package com.worldplanetesolution.aadarshcabuser.model;

public class Lesson {

    private int id;
    private String lesson;
    private String desc;
    private String timestamp;
    private String request;

    public Lesson(int id, String lesson, String desc, String timestamp, String request) {
        this.id = id;
        this.lesson = lesson;
        this.desc = desc;
        this.timestamp = timestamp;
        this.request = request;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLesson() {
        return lesson;
    }

    public void setLesson(String lesson) {
        this.lesson = lesson;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getRequest() {
        return request;
    }

    public void setRequest(String request) {
        this.request = request;
    }

    @Override
    public String toString() {
        return "Lesson{" +
                "id=" + id +
                ", lesson='" + lesson + '\'' +
                ", desc='" + desc + '\'' +
                ", timestamp='" + timestamp + '\'' +
                ", request='" + request + '\'' +
                '}';
    }
}
