package com.Nexus.Nexus.services;

import com.Nexus.Nexus.models.MyUserDetails;
import com.Nexus.Nexus.models.UserData;
import com.Nexus.Nexus.repository.UserDataRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MyUserDetailsService implements UserDetailsService {

    private final UserDataRepo userDataRepo;

    MyUserDetailsService(UserDataRepo userDataRepo){
        this.userDataRepo = userDataRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserData userData = userDataRepo.findByUsername(username)
                .orElseThrow(()->new UsernameNotFoundException("User Not Found"));
        return new MyUserDetails(userData);
    }

}
