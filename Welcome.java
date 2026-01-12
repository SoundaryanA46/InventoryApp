package com.projectexample.infosys.Controller;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController()
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class Welcome {

    @GetMapping("/hello")
    public String hello(){
        return "Again Welcome's you";
    }

    private Map<String , String> users = new HashMap<>();

    @PostMapping("/datalog")
    public String login(@RequestBody Map<String,String> payload){
        String username = payload.get("username");
        String password = payload.get("password");

        users.put(username,password);

        return "User"+username+"saved successfully";
    }
}
