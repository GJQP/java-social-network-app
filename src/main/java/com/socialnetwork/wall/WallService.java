package com.socialnetwork.wall;

import java.util.ArrayList;
import java.util.List;

import com.socialnetwork.account.Account;
import com.socialnetwork.post.Post;
import com.socialnetwork.post.TimelineInterface;

public class WallService {
    
    public List<TimelineInterface> getWall(Account account){

        List<PostCreatedEvent> unsortedWallMessages = new ArrayList<>();

        for (Post post : account.getTimeline()){
            unsortedWallMessages.add(new PostCreatedEvent(account, post));
        }

        for (Account followingAccount : account.getFollowing()) {
            for (Post post : followingAccount.getTimeline())
                unsortedWallMessages.add(new PostCreatedEvent(followingAccount, post));
        }

        List<PostCreatedEvent> sortedWallMessages = unsortedWallMessages.stream()
            .sorted((post1, post2) -> Post.compare(post1.getPost(), post2.getPost()))
            .toList();

        List<TimelineInterface> wallMessages = new ArrayList<>(sortedWallMessages);

        return wallMessages;

    }

    public void handlePostCreated(PostCreatedEvent event) {

    }

}
