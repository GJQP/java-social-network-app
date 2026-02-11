package com.socialnetwork.post;

import com.socialnetwork.account.Account;

public record PostCreatedEvent(Account account, Post post) {

}
