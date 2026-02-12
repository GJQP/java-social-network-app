package com.socialnetwork.infrastructure;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.socialnetwork.account.Account;
import com.socialnetwork.post.Post;
import com.socialnetwork.wall.WallPost;

public class WallRepositoryImplTest {
    
    @Test
    public void saveOwnTimeline() {
        WallRepositoryImpl wallRepository = new WallRepositoryImpl();

        Account account = new Account("Bob");
        account.writeMessage("Damn! We lost!");
        account.writeMessage("Good game though.");

        List<WallPost> wallPosts = new ArrayList<>();
        for (Post post : account.getTimeline()){
            wallPosts.add(new WallPost(account, post));
        }

        wallRepository.save(account, wallPosts);

    }

    @Test
    public void getSavedTimeline() {
        WallRepositoryImpl wallRepository = new WallRepositoryImpl();

        Account account = new Account("Bob");
        account.writeMessage("Damn! We lost!");
        account.writeMessage("Good game though.");

        List<WallPost> wallPosts = new ArrayList<>();
        for (Post post : account.getTimeline()){
            wallPosts.add(new WallPost(account, post));
        }

        wallRepository.save(account, wallPosts);

        assertThat(wallRepository.getWallPostsByAccount(account))
            .isNotNull()
            .isPresent().get()
            .isEqualTo(wallPosts);
    }
}
