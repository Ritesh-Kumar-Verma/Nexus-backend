package com.Nexus.Nexus.services;


import com.Nexus.Nexus.models.ProfileDTO;
import com.Nexus.Nexus.models.UserData;
import com.Nexus.Nexus.repository.UserDataRepo;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.HandlerMapping;

import java.util.Optional;

@Service
public class LoginService {

    private final UserDataRepo userDataRepo;
    private final JWTService jwtService;
    BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder(10);
    private final AuthenticationProvider authenticationProvider;

    LoginService(UserDataRepo userDataRepo, JWTService jwtService,AuthenticationProvider authenticationProvider ){
        this.userDataRepo = userDataRepo;
        this.jwtService =jwtService;
        this.authenticationProvider = authenticationProvider;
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
        Authentication authentication = authenticationProvider.authenticate(new UsernamePasswordAuthenticationToken(userData.getUsername(),userData.getPassword()));

        if(authentication.isAuthenticated()){
            return ResponseEntity.ok(jwtService.getToken(userData));
        }
        return new ResponseEntity<>("Wrong Username or Password",HttpStatus.UNAUTHORIZED);
    }


    public ProfileDTO getProfile(String username) {

        UserData userData = userDataRepo.findByUsername(username)
                .orElseThrow(()->new UsernameNotFoundException("Username Not Found"));
        return new ProfileDTO(userData.getId(),userData.getUsername(),userData.getAvtar());

    }




}
