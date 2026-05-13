package com.Nexus.Nexus.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "friendships" , uniqueConstraints = {
        @UniqueConstraint(columnNames = {"sender_id","receiver_id"})
})
@Getter
@Setter
@NoArgsConstructor
public class Friendships {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "sender_id",nullable = false)
    private UserData sender;

    @ManyToOne
    @JoinColumn(name = "receiver_id",nullable = false)
    private UserData receiver;

    @Enumerated(EnumType.STRING)
    private FriendshipStatus friendshipStatus;

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate(){
        createdAt = LocalDateTime.now();
    }

    public Friendships(UserData sender, UserData receiver, FriendshipStatus friendshipStatus) {
        this.sender = sender;
        this.receiver = receiver;
        this.friendshipStatus = friendshipStatus;
    }
}
