package com.example.onlineexam.repository;
import java.util.List;
import com.example.onlineexam.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // REGISTER USER
    public int registerUser(User user) {

        String sql = "INSERT INTO users(name,email,password,role) VALUES(?,?,?,?)";

        return jdbcTemplate.update(
                sql,
                user.getName(),
                user.getEmail(),
                user.getPassword(),
                user.getRole()
        );
    }

    // LOGIN USER
    public User loginUser(String email, String password) {

        String sql = "SELECT * FROM users WHERE email=? AND password=?";

        try {

            return jdbcTemplate.queryForObject(
                    sql,
                    (rs, rowNum) -> new User(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password"),
                            rs.getString("role")
                    ),
                    email,
                    password
            );

        } catch (Exception e) {
            return null;
        }
    }
    public List<User> getAllStudents() {

        String sql =
            "SELECT * FROM users WHERE role='student'";
    
        return jdbcTemplate.query(
    
                sql,
    
                (rs, rowNum) -> new User(
    
                        rs.getInt("id"),
    
                        rs.getString("name"),
    
                        rs.getString("email"),
    
                        rs.getString("password"),
    
                        rs.getString("role")
                )
        );
    }
    public int getTotalStudents() {

        String sql =
            "SELECT COUNT(*) FROM users WHERE role='student'";
    
        return jdbcTemplate.queryForObject(
                sql,
                Integer.class
        );
    }
}