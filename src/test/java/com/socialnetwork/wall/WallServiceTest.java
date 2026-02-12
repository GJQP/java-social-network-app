package com.socialnetwork.wall;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.socialnetwork.account.Account;
import com.socialnetwork.account.NewFollowerEvent;
import com.socialnetwork.infrastructure.InMemoryWallRepository;
import com.socialnetwork.post.PostCreatedEvent;

public class WallServiceTest {

    private WallService wallService;
    private WallRepository wallRepository;

    @BeforeEach
    public void setUp() {
        wallRepository = new InMemoryWallRepository();
        wallService = new WallService(wallRepository);
    }
    
    @Test
    public void getWallMessagesFromAccount() throws Exception{

        Account followingAccount1 = new Account("Alice");
        Account followingAccount2 = new Account("Bob");
        Account account = new Account("Charlie");

        writeMessage(followingAccount1, "I love the weather today");
        writeMessage(followingAccount2,"Damn! We lost!");
        writeMessage(followingAccount2,"Good game though.");

        follow(account, followingAccount1);
        follow(account, followingAccount2);

        assertThat(wallService.getWall(account))
            .hasSize(3);

        assertThat(wallService.getWall(account).get(0).getTimelineMessage())
            .startsWith("Bob - Good game though.")
            .endsWith("ago)");
        
        writeMessage(account, "I'm in New York today! Anyone want to have a coffee?");

        assertThat(wallService.getWall(account))
            .hasSize(4);

        assertThat(wallService.getWall(account).get(0).getTimelineMessage())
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
