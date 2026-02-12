package com.socialnetwork.infrastructure;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.socialnetwork.account.Account;
import com.socialnetwork.wall.WallPost;
import com.socialnetwork.wall.WallRepository;

public class InMemoryWallRepository implements WallRepository {
    
    public InMemoryWallRepository() {
        wallMessages = new HashMap<>();
    }

    private final Map<Account, List<WallPost>> wallMessages;

    @Override
    public Optional<List<WallPost>> getWallPostsByAccount(Account account) {

        if (wallMessages.containsKey(account)) return Optional.of(wallMessages.get(account));
        else return Optional.empty();

    }

    @Override
    public List<WallPost> save(Account follower, List<WallPost> wallPosts) {
        wallMessages.put(follower, wallPosts);
        return wallPosts;
    }

}
