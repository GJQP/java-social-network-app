package com.socialnetwork.account;

import java.util.Set;
import java.util.Stack;

import com.socialnetwork.post.Post;

public class Account {
    
    private String name;

    public Account(String name){
        this.name = name;
    }

    public void writeMessage(String message){}

    public void follow(Account account){}

    public String getAccountName() {
        return "";
    }

    public Set<Account> getFollowing() {
        return null;
    }
    
    public Stack<Post> getTimeline() {
        return null;
    }

}
