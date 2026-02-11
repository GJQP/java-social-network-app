package com.socialnetwork.infrastructure;

import java.util.ArrayList;
import java.util.List;

import com.socialnetwork.post.PostCreatedEvent;
import com.socialnetwork.post.PostCreatedListener;

public class InMemoryPostCreatedPublisher {

    private final List<PostCreatedListener> listeners = new ArrayList<>();

    public void subscribe(PostCreatedListener listener) {
        listeners.add(listener);
    }

    public void publish(PostCreatedEvent event) {
        for (PostCreatedListener listener: listeners) {
            listener.handleEvent(event);
        }
    }
    
}
