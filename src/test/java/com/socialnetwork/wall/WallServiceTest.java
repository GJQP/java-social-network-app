package com.socialnetwork.wall;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import com.socialnetwork.account.Account;

public class WallServiceTest {
    
    @Test
    public void getWallMessagesFromAccount(){

        Account followingAccount1 = new Account("Alice");
        Account followingAccount2 = new Account("Bob");
        Account account = new Account("Charlie");

        
        followingAccount1.writeMessage("I love the weather today");
        followingAccount2.writeMessage("Damn! We lost!");
        followingAccount2.writeMessage("Good game though.");

        account.follow(followingAccount1);
        account.follow(followingAccount2);

        WallService wall = new WallService();

        assertThat(wall.getWall(account))
            .hasSize(3);

        assertThat(wall.getWall(account).get(0).getTimelineMessage())
            .startsWith("Good game though.")
            .endsWith("ago)");

        account.writeMessage("I'm in New York today! Anyone want to have a coffee?");

        assertThat(wall.getWall(account))
            .hasSize(4);

        assertThat(wall.getWall(account).get(0).getTimelineMessage())
            .startsWith("I'm in New York today! Anyone want to have a coffee?")
            .endsWith("ago)");

    }

}
