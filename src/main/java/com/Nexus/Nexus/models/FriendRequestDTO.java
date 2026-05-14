package com.Nexus.Nexus.models;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FriendRequestDTO {
    String username;
    String avtar;

    public FriendRequestDTO(String username, String avtar) {
        this.username = username;
        this.avtar = avtar;
    }
}
