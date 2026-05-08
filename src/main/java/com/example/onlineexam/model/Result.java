package com.example.onlineexam.model;

public class Result {

    private Integer id;
    private Integer user_id;
    private Integer exam_id;
    private Integer score;

    public Result() {
    }

    public Result(Integer id,
                  Integer user_id,
                  Integer exam_id,
                  Integer score) {

        this.id = id;
        this.user_id = user_id;
        this.exam_id = exam_id;
        this.score = score;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUser_id() {
        return user_id;
    }

    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }

    public Integer getExam_id() {
        return exam_id;
    }

    public void setExam_id(Integer exam_id) {
        this.exam_id = exam_id;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }
}

