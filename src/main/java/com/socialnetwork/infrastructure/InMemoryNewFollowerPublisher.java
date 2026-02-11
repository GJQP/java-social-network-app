package com.socialnetwork.infrastructure;

import java.util.ArrayList;
import java.util.List;

import com.socialnetwork.account.NewFollowerEvent;
import com.socialnetwork.account.NewFollowerListener;
import com.socialnetwork.account.NewFollowerPublisher;

public class InMemoryNewFollowerPublisher implements NewFollowerPublisher {

    private final List<NewFollowerListener> listeners = new ArrayList<>();

    public void subscribe(NewFollowerListener listener) {
        listeners.add(listener);
    }

    @Override
    public void publish(NewFollowerEvent event) {
        for (NewFollowerListener listener: listeners) {
            listener.handleEvent(event);
        }
    }
    
}
