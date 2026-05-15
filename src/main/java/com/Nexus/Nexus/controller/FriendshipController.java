package com.Nexus.Nexus.controller;


import com.Nexus.Nexus.models.ChatMessage;
import com.Nexus.Nexus.models.ProfileDTO;
import com.Nexus.Nexus.services.ChatMessageService;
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

    @Autowired
    ChatMessageService chatMessageService;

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
    @GetMapping("/getfriendrequest")
    public ResponseEntity<List<ProfileDTO>> getFriendRequests(Authentication authentication){
        List<ProfileDTO> list = friendshipService.getFriendRequests(authentication.getName());
        return ResponseEntity.ok(list);
    }

    @PostMapping("/acceptfriendrequest")
    public ResponseEntity<String> acceptFriendRequest(@RequestParam String sender,Authentication authentication){

        String res = friendshipService.acceptFriendRequest(sender,authentication.getName());
        return ResponseEntity.ok(res);
    }

    @GetMapping("/getfriends")
    public ResponseEntity<List<ProfileDTO>> getFriends(Authentication authentication){
        List<ProfileDTO> list = friendshipService.getFriends(authentication.getName());
        return ResponseEntity.ok(list);
    }


    @GetMapping("/getchat")
    public ResponseEntity<List<ChatMessage>> getChat(@RequestParam String CurrentUserId, @RequestParam String ActiveChatId){

        List<ChatMessage> list = chatMessageService.getChat(CurrentUserId,ActiveChatId);
        return ResponseEntity.ok(list);

    }





}
