package com.socialnetwork.wall;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.socialnetwork.account.Account;
import com.socialnetwork.events.EventListenerInterface;
import com.socialnetwork.post.TimelineInterface;

public class WallService implements EventListenerInterface<PostCreatedEvent> {

    public WallService() {
        wallMessages = new HashMap<>();
    }

    private final Map<Account, List<PostCreatedEvent>> wallMessages;
    
    public List<TimelineInterface> getWall(Account account){

        List<PostCreatedEvent> posts = wallMessages.get(account);

        if (posts == null) return Collections.emptyList();

        List<PostCreatedEvent> timeline = List.copyOf(posts);
        return new ArrayList<TimelineInterface>(timeline);
    
    }

    public void handleEvent(PostCreatedEvent event) {
        final Account account = event.getAccount();

        // Compute for each follower of the account the wall messages
        for (Account follower : account.getFollowers()) {
            wallMessages.computeIfAbsent(follower, k -> new ArrayList<>());
            wallMessages.get(follower).add(0, event);
        }

    }

}
