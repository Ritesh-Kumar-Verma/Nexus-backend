package com.Nexus.Nexus.repository;

import com.Nexus.Nexus.models.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ChatMessageRepo extends JpaRepository<ChatMessage , UUID> {
    List<ChatMessage> findBySenderIdAndReceiverId(UUID currentUserId, UUID activeChatId);
}
