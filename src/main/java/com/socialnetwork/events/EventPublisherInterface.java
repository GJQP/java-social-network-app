package com.socialnetwork.events;

public interface EventPublisherInterface<E> {
    
    public void publishEvent(E event);

}
