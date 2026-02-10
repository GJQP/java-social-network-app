package com.socialnetwork.events;

public interface EventListenerInterface<E> {
    
    public void handleEvent(E event);

}
