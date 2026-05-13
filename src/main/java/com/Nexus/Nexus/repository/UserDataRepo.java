package com.Nexus.Nexus.repository;


import com.Nexus.Nexus.models.UserData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserDataRepo extends JpaRepository<UserData, UUID> {

    Optional<UserData> findByUsername(String username);

    @Query("SELECT u.username from UserData u WHERE u.username LIKE %:keyword%")
    List<String> findUsernameByKeyword(@Param("keyword") String keyword);
}
