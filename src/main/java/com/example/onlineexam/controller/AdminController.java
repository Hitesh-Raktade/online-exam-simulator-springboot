package com.example.onlineexam.controller;
import com.example.onlineexam.repository.UserRepository;
import com.example.onlineexam.repository.QuestionRepository;
import com.example.onlineexam.repository.ResultRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private ResultRepository resultRepository;



    // DASHBOARD STATS

    @GetMapping("/dashboardStats")
    public Map<String, Integer> getDashboardStats() {

        Map<String, Integer> stats =
            new HashMap<>();

        stats.put(
            "students",
            userRepository.getTotalStudents()
        );

        stats.put(
            "questions",
            questionRepository.getTotalQuestions()
        );

        stats.put(
            "results",
            resultRepository.getTotalResults()
        );

        return stats;
    }
    // STUDENT RESULTS
    @GetMapping("/studentResults/{studentId}")
    public List<Map<String, Object>>
    getStudentResults(
            @PathVariable int studentId
    ) {

        return resultRepository
                .getResultsByStudentId(studentId);
    }
}

