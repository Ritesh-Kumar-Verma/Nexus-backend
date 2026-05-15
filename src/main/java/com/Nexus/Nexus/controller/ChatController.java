package com.Nexus.Nexus.controller;

import com.Nexus.Nexus.models.ChatMessage;
import com.Nexus.Nexus.services.ChatMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ChatController {

    @Autowired
    SimpMessagingTemplate simpMessagingTemplate;

    @Autowired
    ChatMessageService chatMessageService;

    @MessageMapping("/chat")
    public void processMessage(@Payload ChatMessage chatMessage){
//        System.out.println("Sending explicitly to Queue: /queue/chat/" + chatMessage.getReceiverId());

        chatMessageService.saveChat(chatMessage);

        simpMessagingTemplate.convertAndSend(
                "/queue/chat/" + chatMessage.getReceiverId(),
                chatMessage
        );
    }






}