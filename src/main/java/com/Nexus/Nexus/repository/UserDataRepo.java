package com.Nexus.Nexus.repository;


import com.Nexus.Nexus.models.UserData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserDataRepo extends JpaRepository<UserData, UUID> {

    Optional<UserData> findByUsername(String username);
}
