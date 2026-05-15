package com.Nexus.Nexus.services;

import com.Nexus.Nexus.models.ChatMessage;
import com.Nexus.Nexus.repository.ChatMessageRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ChatMessageService {

    @Autowired
    ChatMessageRepo chatMessageRepo;

    public void saveChat(ChatMessage chatMessage) {
        chatMessageRepo.save(chatMessage);
    }

    public List<ChatMessage> getChat(String currentUserId, String activeChatId) {
        List<ChatMessage> list1 = chatMessageRepo.findBySenderIdAndReceiverId(UUID.fromString(currentUserId),UUID.fromString(activeChatId));
        List<ChatMessage> list2 = chatMessageRepo.findBySenderIdAndReceiverId(UUID.fromString(activeChatId),UUID.fromString(currentUserId));

        list1.addAll(list2);
        return list1;
    }
}
