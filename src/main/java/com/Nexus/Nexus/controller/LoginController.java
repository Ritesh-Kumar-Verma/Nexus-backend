package com.Nexus.Nexus.controller;


import com.Nexus.Nexus.models.UserData;
import com.Nexus.Nexus.services.LoginService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class LoginController {

    final LoginService loginService;

    LoginController(LoginService loginService){
        this.loginService = loginService;
    }


    //*************************Methods*******************************************
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserData userData){
        return loginService.registerUser(userData);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserData userData){
        return loginService.login(userData);
    }



}
