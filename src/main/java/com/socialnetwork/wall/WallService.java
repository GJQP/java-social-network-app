package com.socialnetwork.wall;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.socialnetwork.account.Account;
import com.socialnetwork.account.NewFollowerEvent;
import com.socialnetwork.account.NewFollowerListener;
import com.socialnetwork.post.Post;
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

        //Self post should be added
        wallMessages.computeIfAbsent(account, k -> new ArrayList<>());
        wallMessages.get(account).add(0, new WallPost(account, event.post()));

        // Compute for each follower of the account the wall messages
        for (Account follower : account.getFollowers()) {
            wallMessages.computeIfAbsent(follower, k -> new ArrayList<>());
            wallMessages.get(follower).add(0, new WallPost(account, event.post()));
        }

    }

    @Override
    public void handleEvent(NewFollowerEvent event) {
        
        final Account follower = event.follower();
        final Account followed = event.followed();
        
        wallMessages.computeIfAbsent(follower, k -> new ArrayList<>());
        // If there are no posts dont compute the wall
        if (followed.getTimeline().isEmpty()) return;
        
        // Compute for every post of the followed account the wall messages for the new follower
        
        List<WallPost> wallPosts = new ArrayList<>();
        for (Post post : followed.getTimeline()) {
            wallPosts.add(new WallPost(followed, post));
        }
        wallPosts.addAll(wallMessages.get(follower));

        //Order them only if there are existings posts
        if (wallMessages.get(follower).size() > 0){
            wallPosts.sort((p1, p2) -> Post.compare(p1.post(), p2.post()));
        }

        wallMessages.put(follower, wallPosts);
    }

}
