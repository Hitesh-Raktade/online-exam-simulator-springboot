package com.example.onlineexam.controller;
import com.example.onlineexam.model.LoginRequest;
import com.example.onlineexam.model.User;
import com.example.onlineexam.repository.UserRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public String registerUser(@RequestBody User user) {

        int result = userRepository.registerUser(user);

        if(result > 0) {
            return "User Registered Successfully";
        }
        else {
            return "Registration Failed";
        }
    }

    @PostMapping("/login")
    public User loginUser(
            @RequestBody LoginRequest request
    ) {

        return userRepository.loginUser(
                request.getEmail(),
                request.getPassword()
        );
    }
    @GetMapping("/students")
    public List<User> getStudents() {

        return userRepository.getAllStudents();
    }
}