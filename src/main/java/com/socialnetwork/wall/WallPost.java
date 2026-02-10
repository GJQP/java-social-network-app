package com.socialnetwork.wall;

import com.socialnetwork.account.Account;
import com.socialnetwork.post.Post;
import com.socialnetwork.post.TimelineInterface;

/**
 * This class will handle how post are formatted on the wall.
 * 
 */
public class WallPost implements TimelineInterface{

    private Account account;
    private Post post;
    
    public WallPost(Account account, Post post) {
        this.account = account;
        this.post = post;
    }

    @Override
    public String getTimelineMessage() {
        return String.format("%s - %s", account.getAccountName(), post.getTimelineMessage());
    }

    public Post getPost() {
        return post;
    }

}
