package com.socialnetwork.account;

import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

import com.socialnetwork.post.Post;

public class Account {
    
    private String name;
    private Set<Account> following;
    private Stack<Post> timeline;

    public Account(String name){
        this.name = name;
        this.following = new HashSet<Account>();
        this.timeline = new Stack<Post>();
    }

    public void writeMessage(String message){
        timeline.push(new Post(message));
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
    
    public Stack<Post> getTimeline() {
        return timeline;
    }

}
