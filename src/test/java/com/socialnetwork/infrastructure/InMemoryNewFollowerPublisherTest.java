package com.socialnetwork.infrastructure;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;

import com.socialnetwork.account.Account;
import com.socialnetwork.account.NewFollowerEvent;
import com.socialnetwork.account.NewFollowerListener;

public class InMemoryNewFollowerPublisherTest {

    @Test
    void subscribeAndPublishEvent() {

        InMemoryNewFollowerPublisher publisher = new InMemoryNewFollowerPublisher();
        NewFollowerListener listener = mock(NewFollowerListener.class); 

        publisher.subscribe(listener);

        Account account = new Account("Alice");
        Account account2 = new Account("Bob");
        NewFollowerEvent event = new NewFollowerEvent(account, account2);

        publisher.publish(event);

        verify(listener, times(1))
            .handleEvent(event);
    }
}
