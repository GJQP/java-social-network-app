package com.socialnetwork.wall;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import com.socialnetwork.account.Account;

public class WallServiceTest {
    
    @Test
    public void getWallMessagesFromAccount() throws Exception{

        Account followingAccount1 = new Account("Alice");
        Account followingAccount2 = new Account("Bob");
        Account account = new Account("Charlie");

        
        followingAccount1.writeMessage("I love the weather today");
        Thread.sleep(1);
        followingAccount2.writeMessage("Damn! We lost!");
        Thread.sleep(1);
        followingAccount2.writeMessage("Good game though.");
        Thread.sleep(1);
        
        account.follow(followingAccount1);
        account.follow(followingAccount2);

        WallService wall = new WallService();

        assertThat(wall.getWall(account))
            .hasSize(3);

        assertThat(wall.getWall(account).get(0).getTimelineMessage())
            .startsWith("Bob - Good game though.")
            .endsWith("ago)");

        account.writeMessage("I'm in New York today! Anyone want to have a coffee?");

        assertThat(wall.getWall(account))
            .hasSize(4);

        assertThat(wall.getWall(account).get(0).getTimelineMessage())
            .startsWith("Charlie - I'm in New York today! Anyone want to have a coffee?")
            .endsWith("ago)");

    }

}
