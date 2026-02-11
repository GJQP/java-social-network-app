package com.socialnetwork.infrastructure;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;

import com.socialnetwork.account.Account;
import com.socialnetwork.post.PostCreatedEvent;
import com.socialnetwork.post.PostCreatedListener;

public class InMemoryPostCreatedPublisherTest {
    
    @Test
    void subscribeAndPublishEvent() {

        InMemoryPostCreatedPublisher publisher = new InMemoryPostCreatedPublisher();
        PostCreatedListener listener = mock(PostCreatedListener.class); 

        publisher.subscribe(listener);

        Account account = new Account("Alice");
        account.writeMessage("I love the weather today");
        PostCreatedEvent event = new PostCreatedEvent(account, account.getTimeline().get(0));

        publisher.publish(event);

        verify(listener, times(1))
            .handleEvent(event);
    }

}
