package com.socialnetwork.wall;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.socialnetwork.account.Account;
import com.socialnetwork.account.NewFollowerEvent;
import com.socialnetwork.account.NewFollowerListener;
import com.socialnetwork.post.Post;
import com.socialnetwork.post.PostCreatedEvent;
import com.socialnetwork.post.PostCreatedListener;
import com.socialnetwork.post.TimelineInterface;

public class WallService implements PostCreatedListener, NewFollowerListener {

    private WallRepository wallRepository;

    public WallService(WallRepository wallRepository) {
        this.wallRepository = wallRepository;
    }
    
    public List<TimelineInterface> getWall(Account account){

        List<WallPost> posts = wallRepository.getWallPostsByAccount(account).orElse(null);

        if (posts == null) return Collections.emptyList();

        List<TimelineInterface> timeline = List.copyOf(posts);
        return new ArrayList<TimelineInterface>(timeline);
    
    }

    @Override
    public void handleEvent(PostCreatedEvent event) {
        final Account account = event.account();

        //Self post should be added
        List<WallPost> accountWallPosts = wallRepository.getWallPostsByAccount(account).orElse(new ArrayList<>());
        accountWallPosts.add(0, new WallPost(account, event.post()));
        wallRepository.save(account, accountWallPosts);

        // Compute for each follower of the account the wall messages
        for (Account follower : account.getFollowers()) {
            accountWallPosts = wallRepository.getWallPostsByAccount(follower).orElse(new ArrayList<>());
            accountWallPosts.add(0, new WallPost(account, event.post()));
            wallRepository.save(follower, accountWallPosts);
        }

    }

    @Override
    public void handleEvent(NewFollowerEvent event) {
        
        final Account follower = event.follower();
        final Account followed = event.followed();
        
        List<WallPost> followerWallPosts = wallRepository.getWallPostsByAccount(follower).orElse(new ArrayList<>());
        // If there are no posts dont compute the wall
        if (followed.getTimeline().isEmpty()) return;
        
        // Compute for every post of the followed account the wall messages for the new follower
        
        List<WallPost> wallPosts = new ArrayList<>();
        for (Post post : followed.getTimeline()) {
            wallPosts.add(new WallPost(followed, post));
        }
        wallPosts.addAll(followerWallPosts);

        //Order them only if there are existings posts
        if (followerWallPosts.size() > 0){
            wallPosts.sort((p1, p2) -> Post.compare(p1.post(), p2.post()));
        }

        wallRepository.save(follower, wallPosts);
    }

}
