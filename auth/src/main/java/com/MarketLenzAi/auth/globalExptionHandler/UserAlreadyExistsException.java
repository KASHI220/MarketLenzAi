package com.MarketLenzAi.auth.globalExptionHandler;

public class UserAlreadyExistsException extends RuntimeException{
    public UserAlreadyExistsException(String message){
        super(message);
    }
}

