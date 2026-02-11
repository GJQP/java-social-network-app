package com.socialnetwork.application.controller;

import com.socialnetwork.account.Account;
import com.socialnetwork.account.AccountService;
import com.socialnetwork.account.NewFollowerEvent;
import com.socialnetwork.account.NewFollowerPublisher;

public class FollowController {
    
    private final AccountService accountService;
    private final NewFollowerPublisher publisher;

    public FollowController(AccountService accountService, NewFollowerPublisher publisher) {
        this.accountService = accountService;
        this.publisher = publisher;
    }

    public void followAccount(String newFollowerName, String accountName) {
        Account follower = accountService.getOrCreateAccount(newFollowerName);
        Account followed = accountService.getAccount(accountName); 

        follower.follow(followed);

        NewFollowerEvent event = new NewFollowerEvent(follower, followed);
        publisher.publish(event);

    }

}
