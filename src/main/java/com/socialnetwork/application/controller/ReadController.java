package com.socialnetwork.application.controller;

import com.socialnetwork.account.AccountService;
import com.socialnetwork.application.port.ConsoleOutputPort;

public class ReadController {
    
    private final AccountService accountService;
    private final ConsoleOutputPort output;

    public ReadController(AccountService accountService, ConsoleOutputPort output) {
        this.accountService = accountService;
        this.output = output;
    }

    public void getAccountTimeline(String accountName){

    }

}
