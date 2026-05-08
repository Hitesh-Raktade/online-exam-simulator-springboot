package com.example.onlineexam.controller;

import com.example.onlineexam.repository.ResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
public class ResultController {

    @Autowired
    private ResultRepository resultRepository;

    @GetMapping("/studentResults")
    public List<Map<String, Object>> getStudentResults() {

        return resultRepository.getAllStudentResults();
    }

    @GetMapping("/myResults/{studentId}")
    public List<Map<String, Object>> getMyResults(
            @PathVariable int studentId) {

        return resultRepository
                .getResultsForStudent(studentId);
    }
}
