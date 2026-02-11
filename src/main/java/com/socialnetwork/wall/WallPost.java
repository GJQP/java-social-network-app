package com.socialnetwork.wall;

import com.socialnetwork.account.Account;
import com.socialnetwork.post.Post;
import com.socialnetwork.post.TimelineInterface;

/**
 * This class will handle how post are formatted on the wall.
 * 
 */
public record WallPost(Account account, Post post) implements TimelineInterface {

    @Override
    public String getTimelineMessage() {
        return String.format("%s - %s", account.getAccountName(), post.getTimelineMessage());
    }

}
