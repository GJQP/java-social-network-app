package com.socialnetwork.application.controller;

import java.util.List;

import com.socialnetwork.account.Account;
import com.socialnetwork.account.AccountService;
import com.socialnetwork.application.port.ConsoleOutputPort;
import com.socialnetwork.post.TimelineInterface;
import com.socialnetwork.wall.WallService;

public class WallController {
    
    private final WallService wallService;
    private final AccountService accountService;
    private final ConsoleOutputPort consoleOutputPort;

    public WallController(WallService wallService, AccountService accountService, ConsoleOutputPort consoleOutputPort) {
        this.wallService = wallService;
        this.accountService = accountService;        
        this.consoleOutputPort = consoleOutputPort;
    }

    public void getWall(String name) {
        Account account = accountService.getAccount(name);
        List<TimelineInterface> posts = wallService.getWall(account);
        for (TimelineInterface post : posts) {
            consoleOutputPort.print(post.getTimelineMessage());
        }
    }
    
}
