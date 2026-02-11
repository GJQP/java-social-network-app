package com.socialnetwork.wall;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.socialnetwork.account.Account;
import com.socialnetwork.account.NewFollowerEvent;
import com.socialnetwork.account.NewFollowerListener;
import com.socialnetwork.post.PostCreatedEvent;
import com.socialnetwork.post.PostCreatedListener;
import com.socialnetwork.post.TimelineInterface;

public class WallService implements PostCreatedListener, NewFollowerListener{

    public WallService() {
        wallMessages = new HashMap<>();
    }

    private final Map<Account, List<WallPost>> wallMessages;
    
    public List<TimelineInterface> getWall(Account account){

        List<WallPost> posts = wallMessages.get(account);

        if (posts == null) return Collections.emptyList();

        List<TimelineInterface> timeline = List.copyOf(posts);
        return new ArrayList<TimelineInterface>(timeline);
    
    }

    @Override
    public void handleEvent(PostCreatedEvent event) {
        final Account account = event.account();

        // Compute for each follower of the account the wall messages
        for (Account follower : account.getFollowers()) {
            wallMessages.computeIfAbsent(follower, k -> new ArrayList<>());
            wallMessages.get(follower).add(0, new WallPost(event.account(), event.post()));
        }

    }

    @Override
    public void handleEvent(NewFollowerEvent event) {
        
    }

}
