package com.example.onlineexam.repository;

import com.example.onlineexam.model.Result;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ResultRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int saveResult(Result result) {

        String sql = "INSERT INTO results(user_id,exam_id,score) VALUES(?,?,?)";

        return jdbcTemplate.update(
                sql,
                result.getUser_id(),
                result.getExam_id(),
                result.getScore());
    }

    public List<Map<String, Object>> getAllStudentResults() {

        String sql = """

                SELECT
                    users.id,
                    users.name,
                    users.email,
                    exams.title,
                    results.score

                FROM results

                JOIN users
                ON results.user_id = users.id

                JOIN exams
                ON results.exam_id = exams.id

                """;

        return jdbcTemplate.queryForList(sql);
    }

    public int getTotalResults() {

        String sql = "SELECT COUNT(*) FROM results";

        return jdbcTemplate.queryForObject(
                sql,
                Integer.class);
    }

    public List<Map<String, Object>> getResultsByStudentId(int studentId) {

        String sql = """

                SELECT
                exams.title,
                results.score,
                (
                    SELECT COUNT(*)
                    FROM questions
                    WHERE questions.exam_id = exams.id
                ) AS total_questions
                        FROM results

                        JOIN exams
                        ON results.exam_id = exams.id

                        WHERE results.user_id = ?

                        """;

        return jdbcTemplate.queryForList(
                sql,
                studentId);
    }

    public List<Map<String, Object>>
getResultsForStudent(int studentId) {

    String sql = """

        SELECT

            exams.title AS title,

            results.score AS score,

            (
                SELECT COUNT(*)
                FROM questions
                WHERE questions.exam_id = exams.id
            ) AS totalQuestions

        FROM results

        JOIN exams
        ON results.exam_id = exams.id

        WHERE results.user_id = ?

        """;

    return jdbcTemplate.queryForList(
            sql,
            studentId
    );
}
}
