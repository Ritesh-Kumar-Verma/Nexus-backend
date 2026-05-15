package com.Nexus.Nexus.repository;

import com.Nexus.Nexus.models.FriendshipStatus;
import com.Nexus.Nexus.models.Friendships;
import com.Nexus.Nexus.models.UserData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FriendshipsRepo extends JpaRepository<Friendships, UUID> {
    Optional<Friendships> findBySenderAndReceiver(UserData sender, UserData receiver);

    List<Friendships> findByReceiver(UserData userData);

    List<Friendships> findBySenderAndFriendshipStatus(UserData receiverUserData, FriendshipStatus friendshipStatus);

    List<Friendships> findByReceiverAndFriendshipStatus(UserData receiverUserData, FriendshipStatus friendshipStatus);
}
