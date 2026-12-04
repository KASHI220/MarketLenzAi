package com.MarketLenzAi.auth.repository;

import com.MarketLenzAi.auth.entity.UsersInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserInfoRepo extends JpaRepository<UsersInfo, UUID> {
    boolean existsByUserEmail(String email);
    Optional<UsersInfo> findByUserEmail(String email);

}
