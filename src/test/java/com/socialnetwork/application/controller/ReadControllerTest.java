package com.socialnetwork.application.controller;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.socialnetwork.account.Account;
import com.socialnetwork.account.AccountService;
import com.socialnetwork.application.port.ConsoleOutputPort;

public class ReadControllerTest {
    
    private AccountService accountService;
    private ConsoleOutputPort output;
    
    @BeforeEach
    public void setup() {
        
        accountService = mock(AccountService.class);
        Account account = mock(Account.class);
        when(accountService.getOrCreateAccount("Alice")).thenReturn(account);

        output = mock(ConsoleOutputPort.class);
    }


    @Test
    public void readEmptyTimeline() {
        
        ReadController readController = new ReadController(accountService, output);

        readController.getAccountTimeline("Alice");

        verify(accountService, times(1))
            .getOrCreateAccount("Alice");

        verify(output)
            .print("No messages in timeline");

    }

    @Test
    public void readTimelineWithMessages() {

        Account account = new Account("Bob");
        account.writeMessage("Damn! We lost!");
        account.writeMessage("Good game though.");

        when(accountService.getOrCreateAccount("Bob")).thenReturn(account);

        ReadController readController = new ReadController(accountService, output);
        readController.getAccountTimeline("Bob");

        verify(accountService, times(1))
            .getOrCreateAccount("Bob");

        verify(output, atLeast(2))
            .print(anyString());
    }

}
