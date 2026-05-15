package com.Nexus.Nexus.services;

import com.Nexus.Nexus.customexception.ResourceNotFoundException;
import com.Nexus.Nexus.models.ProfileDTO;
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
import java.util.stream.Stream;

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

    public List<ProfileDTO> getFriendRequests(String receiver) {
        Optional<UserData> receiverData = userDataRepo.findByUsername(receiver);
        List<Friendships> list = friendshipsRepo.findByReceiver(receiverData.get());

        List<ProfileDTO> result = list.stream()
                .filter(x->x.getFriendshipStatus() == FriendshipStatus.PENDING)
                .map(x->
            new ProfileDTO(x.getSender().getId(),x.getSender().getUsername(),x.getSender().getAvtar())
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


    public List<ProfileDTO> getFriends(String receiver) {
        UserData receiverUserData = userDataRepo.findByUsername(receiver)
                .orElseThrow(()->new UsernameNotFoundException("Username Not Found"));

        List<Friendships> list1 = friendshipsRepo.findBySenderAndFriendshipStatus(receiverUserData,FriendshipStatus.ACCEPTED);
        List<Friendships> list2 = friendshipsRepo.findByReceiverAndFriendshipStatus(receiverUserData,FriendshipStatus.ACCEPTED);

        List<ProfileDTO> result1 = list1.stream()
                .map(x->new ProfileDTO(x.getReceiver().getId(),x.getReceiver().getUsername(), x.getReceiver().getAvtar())).toList();
        List<ProfileDTO> result2 = list2.stream()
                .map(x->new ProfileDTO(x.getSender().getId(),x.getSender().getUsername(),x.getSender().getAvtar())).toList();
        return Stream.concat(result1.stream(),result2.stream()).toList();



    }
}
