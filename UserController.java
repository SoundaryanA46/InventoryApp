package com.projectexample.infosys.Controller;


import com.projectexample.infosys.Config.JwtUtil;
import com.projectexample.infosys.Dto.LoginRequest;
import com.projectexample.infosys.Dto.LoginResponse;
import com.projectexample.infosys.Entity.User;
import com.projectexample.infosys.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth/erra")
public class UserController {

    @Autowired
    private UserRepo userrepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user){
        Optional<User> existing = userrepo.findByUsername(user.getUsername());

        if(existing.isPresent()){
            return ResponseEntity.badRequest().body("username is already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        if(user.getRole() == null || user.getRole().isBlank()){
            user.setRole("ROLE_USER");
        }
        userrepo.save(user);

        return ResponseEntity.ok("user registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(
            @RequestBody LoginRequest request) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        String token = jwtUtil.generateToken(request.getUsername());
        System.out.println("Token Key Generated :"+ token) ;

        return ResponseEntity.ok(Map.of(
                "token", token,
                "message", "Login successful"
        ));
    }


    @GetMapping("/welcome")
    public String welcome() {
        return "welcome's you";
    }


}
