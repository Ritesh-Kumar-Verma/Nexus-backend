package com.Nexus.Nexus.controller;


import com.Nexus.Nexus.services.FriendshipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class FriendshipController {

    @Autowired
    FriendshipService friendshipService;

    @GetMapping("/search")
    public ResponseEntity<List<String>> search(@RequestParam String query , Authentication authentication){
        List<String> list = friendshipService.search(query,authentication.getName());

        return ResponseEntity.ok(list);
    }

    @PostMapping("/sendfriendrequest")
    public ResponseEntity<String> sendFriendRequest(@RequestParam String receiver, Authentication authentication){
        String message = friendshipService.sendFriendRequest(receiver,authentication.getName());

        return ResponseEntity.ok(message);
    }


}
