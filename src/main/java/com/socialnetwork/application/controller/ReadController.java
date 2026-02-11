package com.socialnetwork.application.controller;

import java.util.List;

import com.socialnetwork.account.AccountService;
import com.socialnetwork.application.port.ConsoleOutputPort;
import com.socialnetwork.post.Post;

public class ReadController {
    
    private final AccountService accountService;
    private final ConsoleOutputPort output;

    public ReadController(AccountService accountService, ConsoleOutputPort output) {
        this.accountService = accountService;
        this.output = output;
    }

    public void getAccountTimeline(String accountName){
        List<Post> posts = accountService.getOrCreateAccount(accountName).getTimeline();

        if (posts.isEmpty()) output.print("No messages in timeline");
        else {
            for (Post post: posts) {
                output.print(post.getTimelineMessage());
            }
        }
    }

}
