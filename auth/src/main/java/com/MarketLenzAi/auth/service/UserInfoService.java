package com.MarketLenzAi.auth.service;

import com.MarketLenzAi.auth.dto.UsersDto;
import com.MarketLenzAi.auth.entity.UsersInfo;
import com.MarketLenzAi.auth.globalExptionHandler.UserAlreadyExistsException;
import com.MarketLenzAi.auth.repository.UserInfoRepo;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserInfoService {
    private final UserInfoRepo userInfoRepo;
    private final PasswordEncoder passwordEncoder;

    public UserInfoService(UserInfoRepo userInfoRepo, PasswordEncoder passwordEncoder) {
        this.userInfoRepo = userInfoRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public UsersInfo saveUserInfo(UsersInfo usersInfo) {
        if (userInfoRepo.existsByUserEmail(usersInfo.getUserEmail())) {
            throw new UserAlreadyExistsException("User with this email Id already exist");
        }
        usersInfo.setUserPassword(passwordEncoder.encode(usersInfo.getUserPassword()));
        return userInfoRepo.save(usersInfo);
    }


    public UsersInfo userLogin(UsersDto usersDto) {
        UsersInfo user = userInfoRepo.findByUserEmail(usersDto.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User with " + usersDto.getEmail() + " not found!"));

        if (!passwordEncoder.matches(usersDto.getPassword(), user.getUserPassword())) {
            throw new BadCredentialsException("Invalid email or password!");
        }

        return user;
    }
}