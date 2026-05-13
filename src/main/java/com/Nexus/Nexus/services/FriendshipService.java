package com.Nexus.Nexus.services;

import com.Nexus.Nexus.models.FriendshipStatus;
import com.Nexus.Nexus.models.Friendships;
import com.Nexus.Nexus.models.UserData;
import com.Nexus.Nexus.repository.FriendshipsRepo;
import com.Nexus.Nexus.repository.UserDataRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FriendshipService {

    @Autowired
    UserDataRepo userDataRepo;

    @Autowired
    FriendshipsRepo friendshipsRepo;

    public List<String> search(String query,String currentUsername) {
        List<String> list = userDataRepo.findUsernameByKeyword(query);
        list.remove(currentUsername);
        return list;
    }

    public String sendFriendRequest(String receiverUsername, String senderUsername) {

        UserData sender = userDataRepo.findByUsername(senderUsername)
                .orElseThrow(()->new UsernameNotFoundException("Username Not Found"));

        UserData receiver = userDataRepo.findByUsername(receiverUsername)
                .orElseThrow(()->new UsernameNotFoundException("Username Not Found"));

        if(sender.equals(receiver)){
            return "Cannot send Request to self";
        }

        Optional<Friendships> existingFriendship = friendshipsRepo.findBySenderAndReceiver(sender,receiver);

        if(existingFriendship.isPresent()){
            return "Friendship Already Exist";
        }

        friendshipsRepo.save(new Friendships(sender,receiver, FriendshipStatus.PENDING));

        return "Friendship saved Succesfully";

    }
}
