package com.example.onlineexam.controller;

import java.util.List;
import com.example.onlineexam.model.Question;
import com.example.onlineexam.repository.QuestionRepository;
import com.example.onlineexam.model.ExamSubmission;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.onlineexam.model.Result;
import com.example.onlineexam.repository.ResultRepository;
import org.springframework.web.bind.annotation.*;

@RestController
public class QuestionController {
    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private ResultRepository resultRepository;

    @PostMapping("/addQuestion")
    public String addQuestion(@RequestBody Question question) {

        int result = questionRepository.addQuestion(question);

        if (result > 0) {
            return "Question Added Successfully";
        } else {
            return "Failed To Add Question";
        }
    }

    @GetMapping("/questions/{examId}")
    public List<Question> getQuestions(@PathVariable int examId) {

        return questionRepository.getQuestionsByExamId(examId);
    }

    @PostMapping("/submitExam")
    public String submitExam(
            @RequestBody ExamSubmission submission) {

        int score = questionRepository.evaluateExam(submission);

        int totalQuestions =

                questionRepository
                        .getQuestionsByExamId(
                                submission.getExamId())
                        .size();

        Result result = new Result();

        result.setUser_id(
                submission.getUserId());

        result.setExam_id(
                submission.getExamId());

        result.setScore(score);

        resultRepository.saveResult(result);

        return score + "/" + totalQuestions;
    }

    @GetMapping("/allQuestions")
    public List<Question> getAllQuestions() {

        return questionRepository.getAllQuestions();
    }

    @DeleteMapping("/deleteQuestion/{id}")
    public String deleteQuestion(@PathVariable int id) {

        int result = questionRepository.deleteQuestion(id);

        if (result > 0) {
            return "Question Deleted Successfully";
        } else {
            return "Question Not Found";
        }
    }

}
