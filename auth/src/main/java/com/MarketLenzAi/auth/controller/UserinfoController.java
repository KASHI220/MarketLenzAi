package com.MarketLenzAi.auth.controller;

import com.MarketLenzAi.auth.entity.UsersInfo;
import com.MarketLenzAi.auth.service.UserInfoService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
public class UserinfoController {
    private final UserInfoService userInfoService;
    public UserinfoController(UserInfoService userInfoService){
        this.userInfoService=userInfoService;
    }
    @PostMapping("/register")
    public UsersInfo registerUserInfo(@Validated @RequestBody UsersInfo usersInfo){
        userInfoService.saveUserInfo(usersInfo);
        return usersInfo;
    }
}
