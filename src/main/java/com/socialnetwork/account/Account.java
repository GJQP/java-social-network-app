package com.socialnetwork.account;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.socialnetwork.post.Post;

public class Account {
    
    private String name;
    private Set<Account> following;
    private List<Post> timeline;

    public Account(String name){
        this.name = name;
        this.following = new HashSet<Account>();
        this.timeline = new ArrayList<Post>();
    }

    public void writeMessage(String message){
        timeline.add(0,new Post(message));
    }

    public void follow(Account account){
        following.add(account);
    }

    public String getAccountName() {
        return name;
    }

    public Set<Account> getFollowing() {
        return following;
    }
    
    public List<Post> getTimeline() {
        return List.copyOf(timeline);
    }

}
