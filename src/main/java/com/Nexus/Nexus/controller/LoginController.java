package com.Nexus.Nexus.controller;


import com.Nexus.Nexus.models.ProfileDTO;
import com.Nexus.Nexus.models.UserData;
import com.Nexus.Nexus.services.LoginService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class LoginController {

    final LoginService loginService;

    LoginController(LoginService loginService){
        this.loginService = loginService;
    }


    //*************************Methods*******************************************


    @GetMapping("/health")
    public ResponseEntity<String> health(){
        return ResponseEntity.ok("All Good :)");
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserData userData){
        return loginService.registerUser(userData);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserData userData){
        return loginService.login(userData);
    }

    @GetMapping("/getprofile")
    public ResponseEntity<ProfileDTO> getProfile(Authentication authentication){
        return ResponseEntity.ok(loginService.getProfile(authentication.getName()));
    }


}
