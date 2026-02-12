package com.socialnetwork.wall;

import java.util.List;
import java.util.Optional;

import com.socialnetwork.account.Account;

public interface WallRepository {
    
    public Optional<List<WallPost>> getWallPostsByAccount(Account account);

    public List<WallPost> save(Account follower, List<WallPost> wallPosts);

}
