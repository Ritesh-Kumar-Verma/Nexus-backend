package com.Nexus.Nexus.services;


import com.Nexus.Nexus.models.UserData;
import com.Nexus.Nexus.repository.UserDataRepo;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.HandlerMapping;

import java.util.Optional;

@Service
public class LoginService {

    private final UserDataRepo userDataRepo;
    private final JWTService jwtService;
    private final HandlerMapping resourceHandlerMapping;
    BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder(10);

    LoginService(UserDataRepo userDataRepo, JWTService jwtService, @Nullable HandlerMapping resourceHandlerMapping){
        this.userDataRepo = userDataRepo;
        this.jwtService =jwtService;
        this.resourceHandlerMapping = resourceHandlerMapping;
    }

    //********************************** methods********************************************
    public ResponseEntity<String> registerUser(UserData userData) {
        Optional<UserData> userData1 = userDataRepo.findByUsername(userData.getUsername());
        if(userData1.isPresent()){
            return new ResponseEntity<>("Username Already Exist",HttpStatus.CONFLICT);
        }
        userData.setPassword(bCryptPasswordEncoder.encode(userData.getPassword()));
        userDataRepo.save(userData);
        return ResponseEntity.ok(jwtService.getToken(userData));
    }

    //to be implemented
    public ResponseEntity<String> login(UserData userData){





        return ResponseEntity.ok("To be Implemented");
    }



}
