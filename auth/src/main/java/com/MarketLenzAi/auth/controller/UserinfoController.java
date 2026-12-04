package com.MarketLenzAi.auth.controller;

import com.MarketLenzAi.auth.dto.UsersDto;
import com.MarketLenzAi.auth.entity.UsersInfo;
import com.MarketLenzAi.auth.service.UserInfoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/auth")
public class UserinfoController {
    private final UserInfoService userInfoService;
    private final AuthenticationManager authenticationManager;
    public UserinfoController(UserInfoService userInfoService, AuthenticationManager authenticationManager){
        this.userInfoService=userInfoService;
        this.authenticationManager= authenticationManager;
    }
    @PostMapping("/register")
    public UsersInfo registerUserInfo(@Validated @RequestBody UsersInfo usersInfo){
        userInfoService.saveUserInfo(usersInfo);
        return usersInfo;
    }
    @PostMapping("/login")
    public ResponseEntity<?> loginUserInfo(@Validated @RequestBody UsersDto usersDto) {
        try {
            UsersInfo loggedInUser = userInfoService.userLogin(usersDto);
            return ResponseEntity.ok(loggedInUser);
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }
}
