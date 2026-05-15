package com.Nexus.Nexus.models;


import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class ProfileDTO {
    UUID id;
    String username;
    String avtar;

    public ProfileDTO(UUID id,String username, String avtar) {
        this.id = id;
        this.username = username;
        this.avtar = avtar;
    }
}
