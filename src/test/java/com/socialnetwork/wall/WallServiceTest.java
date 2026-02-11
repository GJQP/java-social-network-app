package com.socialnetwork.wall;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import com.socialnetwork.account.Account;
import com.socialnetwork.account.NewFollowerEvent;
import com.socialnetwork.post.PostCreatedEvent;

public class WallServiceTest {

    private WallService wallService;

    @BeforeEach
    public void setUp() {
        wallService = new WallService();
    }
    
    @Test
    @Disabled("Test will now focus on event handling")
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

    @Test
    public void handlePostCreatedEventWhenAccountAlreadyFollows() {

        Account follower1 = new Account("Charlie");
        Account account = new Account("Alice");
        Account follower2 = new Account("Bob");

        follower1.follow(account);
        follower2.follow(account);

        writeMessage(account, "I love the weather today");

        assertThat(wallService.getWall(follower1).get(0).getTimelineMessage())
            .startsWith("Alice - I love the weather today");

        assertThat(wallService.getWall(follower2).get(0).getTimelineMessage())
            .startsWith("Alice - I love the weather today");

    }

    @Test
    public void handleNewFollowerEvent() {

        Account account = new Account("Alice");
        account.writeMessage("I love the weather today");

        Account follower1 = new Account("Charlie");
        Account follower2 = new Account("Bob");

        follow(follower1, account);
        follow(follower2, account);

        assertThat(wallService.getWall(follower1))
            .hasSize(1);

        assertThat(wallService.getWall(follower1).get(0).getTimelineMessage())
            .startsWith("Alice - I love the weather today");

        assertThat(wallService.getWall(follower2).get(0).getTimelineMessage())
            .startsWith("Alice - I love the weather today");
    }

    private void follow(Account follower, Account account) {
        follower.follow(account);
        NewFollowerEvent event = new NewFollowerEvent(follower, account);
        wallService.handleEvent(event);
    }

    private void writeMessage(Account account, String message) {
        account.writeMessage(message);
        PostCreatedEvent event = new PostCreatedEvent(account, account.getTimeline().get(0));
        wallService.handleEvent(event);
    }

}
