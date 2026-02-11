package com.socialnetwork.infrastructure;

import java.util.ArrayList;
import java.util.List;

import com.socialnetwork.account.NewFollowerEvent;
import com.socialnetwork.account.NewFollowerListener;

public class InMemoryNewFollowerPublisher {

    private final List<NewFollowerListener> listeners = new ArrayList<>();

    public void subscribe(NewFollowerListener listener) {
        listeners.add(listener);
    }

    public void publish(NewFollowerEvent event) {
        for (NewFollowerListener listener: listeners) {
            listener.handleEvent(event);
        }
    }
    
}
