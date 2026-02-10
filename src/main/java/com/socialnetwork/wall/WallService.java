package com.socialnetwork.wall;

import java.util.ArrayList;
import java.util.List;

import com.socialnetwork.account.Account;
import com.socialnetwork.post.Post;

public class WallService {
    
    public List<Post> getWall(Account account){

        List<Post> unsortedWallMessages = new ArrayList<>();

        unsortedWallMessages.addAll(account.getTimeline());

        for (Account followingAccount : account.getFollowing()) {
            unsortedWallMessages.addAll(followingAccount.getTimeline());
        }

        List<Post> sortedWallMessages = unsortedWallMessages.stream()
            .sorted((post1, post2) -> Long.compare(post2.getPublishedInstantValue(), post1.getPublishedInstantValue()))
            .toList();
       
        return sortedWallMessages;
    }

}
