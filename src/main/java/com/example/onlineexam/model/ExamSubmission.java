package com.example.onlineexam.model;
import java.util.Map;
public class ExamSubmission {

    private Integer userId;
    private Integer examId;

    private Map<Integer, String> answers;

    public ExamSubmission() {
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getExamId() {
        return examId;
    }

    public void setExamId(Integer examId) {
        this.examId = examId;
    }

    public Map<Integer, String> getAnswers() {
        return answers;
    }

    public void setAnswers(Map<Integer, String> answers) {
        this.answers = answers;
    }
}

