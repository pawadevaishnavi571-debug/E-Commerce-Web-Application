package com.project.spring_e_commerce_project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.project.spring_e_commerce_project.dto.RequestLogin;
import com.project.spring_e_commerce_project.dto.ResponseLogin;
import com.project.spring_e_commerce_project.entity.User;
import com.project.spring_e_commerce_project.security.JwtUtil;
import com.project.spring_e_commerce_project.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    // REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<ResponseLogin> login(@RequestBody RequestLogin request) {

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        String token = jwtUtil.generateToken(request.getEmail());

        return ResponseEntity.ok(
                new ResponseLogin("Login successful", true, token)
        );
    }

    // GET ALL USERS
    @GetMapping
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return service.getUserById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return service.updateUser(id, user);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        return service.deleteUser(id);
    }
}

//{----------> user/  register---------> 1st register
//	  "name": "Bhoomi",
//	  "email": "bhoomi@gmail.com",
//	  "password": "5878641"
//	}




//{-----------> user/  login----------->login
//	  "email": "basamma@gmail.com",
//	  "password": "123456"
//	}


//{-------->update
//	  "name": "Basamma Y",
//	  "email": "basammay@gmail.com",
//	  "password": "abcdef"
//	}