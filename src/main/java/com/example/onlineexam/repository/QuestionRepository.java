package com.example.onlineexam.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.onlineexam.model.ExamSubmission;
import com.example.onlineexam.model.Question;

@Repository
public class QuestionRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ADD QUESTION
    public int addQuestion(Question question) {

        try {

            String sql =
                "INSERT INTO questions(exam_id,question,option_a,option_b,option_c,option_d,correct_answer) VALUES(?,?,?,?,?,?,?)";

            return jdbcTemplate.update(
                    sql,
                    question.getExam_id(),
                    question.getQuestion(),
                    question.getOption_a(),
                    question.getOption_b(),
                    question.getOption_c(),
                    question.getOption_d(),
                    question.getCorrect_answer());

        } catch (Exception e) {

            e.printStackTrace();

            return 0;
        }
    }

    // GET QUESTIONS BY EXAM ID
    public List<Question> getQuestionsByExamId(int examId) {

        String sql =
            "SELECT * FROM questions WHERE exam_id=?";

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new Question(
                        rs.getInt("id"),
                        rs.getInt("exam_id"),
                        rs.getString("question"),
                        rs.getString("option_a"),
                        rs.getString("option_b"),
                        rs.getString("option_c"),
                        rs.getString("option_d"),
                        rs.getString("correct_answer")),
                examId);
    }

    // EVALUATE EXAM
    public int evaluateExam(ExamSubmission submission) {

        int score = 0;

        String sql =
            "SELECT * FROM questions WHERE exam_id=?";

        List<Question> questions =
            jdbcTemplate.query(
                    sql,
                    (rs, rowNum) -> new Question(
                            rs.getInt("id"),
                            rs.getInt("exam_id"),
                            rs.getString("question"),
                            rs.getString("option_a"),
                            rs.getString("option_b"),
                            rs.getString("option_c"),
                            rs.getString("option_d"),
                            rs.getString("correct_answer")),
                    submission.getExamId());

        for (Question q : questions) {

            String userAnswer =
                submission.getAnswers().get(q.getId());

            if (userAnswer != null &&
                userAnswer.trim()
                    .equalsIgnoreCase(
                        q.getCorrect_answer().trim())) {

                score++;
            }
        }

        return score;
    }

    // GET ALL QUESTIONS
    public List<Question> getAllQuestions() {

        String sql =
            "SELECT * FROM questions";

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new Question(
                        rs.getInt("id"),
                        rs.getInt("exam_id"),
                        rs.getString("question"),
                        rs.getString("option_a"),
                        rs.getString("option_b"),
                        rs.getString("option_c"),
                        rs.getString("option_d"),
                        rs.getString("correct_answer")));
    }

    // TOTAL QUESTIONS
    public int getTotalQuestions() {

        String sql =
            "SELECT COUNT(*) FROM questions";

        return jdbcTemplate.queryForObject(
                sql,
                Integer.class);
    }

    // DELETE QUESTION
    public int deleteQuestion(int id) {

        String sql =
            "DELETE FROM questions WHERE id=?";

        return jdbcTemplate.update(sql, id);
    }
}