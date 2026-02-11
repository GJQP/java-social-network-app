package com.socialnetwork.infrastructure;

import java.util.ArrayList;
import java.util.List;

import com.socialnetwork.post.PostCreatedEvent;
import com.socialnetwork.post.PostCreatedListener;
import com.socialnetwork.post.PostCreatedPublisher;

public class InMemoryPostCreatedPublisher implements PostCreatedPublisher {

    private final List<PostCreatedListener> listeners = new ArrayList<>();

    public void subscribe(PostCreatedListener listener) {
        listeners.add(listener);
    }

    @Override
    public void publish(PostCreatedEvent event) {
        for (PostCreatedListener listener: listeners) {
            listener.handleEvent(event);
        }
    }
    
}
