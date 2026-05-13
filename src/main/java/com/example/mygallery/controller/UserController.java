package com.example.mygallery.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.mygallery.Dto.UserDto;
import com.example.mygallery.entity.User;
import com.example.mygallery.repository.UserRepo;
import com.example.mygallery.security.Jwt;


@Controller
public class UserController {

    @Autowired
    UserRepo ur;

    @GetMapping("/")
    public String getMethodName() {
        return "login.html";
    }

    @PostMapping("/signup")
    @ResponseBody
    public ResponseEntity<Object> signUp(@RequestBody UserDto userDto) {
        try {
            ur.save(new User(userDto));
            return new ResponseEntity<>(HttpStatusCode.valueOf(200));
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatusCode.valueOf(401));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody Map<String, String> req) {
        if (!req.containsKey("email") || req.get("email").equals("")) {
            return new ResponseEntity<>("missing email", HttpStatusCode.valueOf(400));
        }
        if (!req.containsKey("password") || req.get("password").equals("")) {
            return new ResponseEntity<>("missing password", HttpStatusCode.valueOf(400));
        }

        String email = req.get("email");
        String password = req.get("password");

        try {
            User user = ur.getByEmailAndPassword(email, password);
            if (user == null) {
                return new ResponseEntity<>("User Not Found", HttpStatusCode.valueOf(404));
            }
            String tkn = Jwt.encrypt(new UserDto(user));
            HashMap<String, String> res = new HashMap<>();
            res.put("token", tkn);
            return new ResponseEntity<>(res, HttpStatusCode.valueOf(200));
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return new ResponseEntity<>(" Internal Server error", HttpStatusCode.valueOf(500));
        }

    }



    @GetMapping("/allusers")
    @ResponseBody
    public List<User> getAllUsers() {
        List<User> users = ur.findAll();
        return users;
    }
    


    @GetMapping("/u/{userId}")
    @ResponseBody
    public UserDto getMethodName(@PathVariable String userId) {
        return new UserDto(ur.findById(userId).get());
    }
    

}
