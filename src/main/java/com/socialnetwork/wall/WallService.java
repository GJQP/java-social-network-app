package com.socialnetwork.wall;

import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

import com.socialnetwork.account.Account;
import com.socialnetwork.post.Post;
import com.socialnetwork.post.TimelineInterface;

public class WallService {
    
    public List<TimelineInterface> getWall(Account account){

        List<WallPost> unsortedWallMessages = new ArrayList<>();

        for (Post post : account.getTimeline()){
            unsortedWallMessages.add(new WallPost(account, post));
        }

        for (Account followingAccount : account.getFollowing()) {
            for (Post post : followingAccount.getTimeline())
                unsortedWallMessages.add(new WallPost(followingAccount, post));
        }

        List<WallPost> sortedWallMessages = unsortedWallMessages.stream()
            .sorted((post1, post2) -> Post.compare(post1.getPost(), post2.getPost()))
            .toList();

        List<TimelineInterface> wallMessages = new ArrayList<>(sortedWallMessages);

        return wallMessages;

    }

}
