package com.socialnetwork.application.controller;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import com.socialnetwork.account.Account;
import com.socialnetwork.account.AccountService;
import com.socialnetwork.application.port.ConsoleOutputPort;
import com.socialnetwork.wall.WallService;

public class WallControllerTest {
    
    private WallService wallService;
    private AccountService accountService;
    private ConsoleOutputPort consoleOutputPort;

    @Test
    public void getAccountWall() {

        wallService = mock(WallService.class);
        accountService = mock(AccountService.class);

        Account account = new Account("Charlie");

        when(accountService.getAccount("Charlie")).thenReturn(account);

        WallController wallController = new WallController(wallService, accountService, consoleOutputPort);

        wallController.getWall("Charlie");

        verify(accountService, times(1))
            .getAccount("Charlie");

        verify(wallService, times(1))
            .getWall(account);

    }

}
