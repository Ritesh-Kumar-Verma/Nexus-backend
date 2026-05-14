package com.Nexus.Nexus.services;

import com.Nexus.Nexus.customexception.ResourceNotFoundException;
import com.Nexus.Nexus.models.FriendRequestDTO;
import com.Nexus.Nexus.models.FriendshipStatus;
import com.Nexus.Nexus.models.Friendships;
import com.Nexus.Nexus.models.UserData;
import com.Nexus.Nexus.repository.FriendshipsRepo;
import com.Nexus.Nexus.repository.UserDataRepo;
import org.springframework.beans.factory.annotation.Autowired;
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

    public List<FriendRequestDTO> getFriendRequests(String receiver) {
        Optional<UserData> receiverData = userDataRepo.findByUsername(receiver);
        List<Friendships> list = friendshipsRepo.findByReceiver(receiverData.get());

        List<FriendRequestDTO> result = list.stream()
                .filter(x->x.getFriendshipStatus() == FriendshipStatus.PENDING)
                .map(x->
            new FriendRequestDTO(x.getSender().getUsername(),x.getSender().getAvtar())
        ).toList();

        return result;
    }

    public String acceptFriendRequest(String sender, String receiver) {

        UserData senderUserData = userDataRepo.findByUsername(sender)
                .orElseThrow(()->new UsernameNotFoundException("Username Not Found"));
        UserData receiverUserData = userDataRepo.findByUsername(receiver)
                .orElseThrow(()->new UsernameNotFoundException("Username Not Found"));

        Friendships friendship= friendshipsRepo.findBySenderAndReceiver(senderUserData,receiverUserData)
                .orElseThrow(()->new ResourceNotFoundException("Friendship Not Found"));
        if(friendship.getFriendshipStatus() != FriendshipStatus.PENDING ){
            throw new IllegalStateException("Friendship Already been handled");
        }
        friendship.setFriendshipStatus(FriendshipStatus.ACCEPTED);

        friendshipsRepo.save(friendship);

        return "Accepted";

    }




}
