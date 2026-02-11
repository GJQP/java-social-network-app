package com.socialnetwork.post;

public interface PostCreatedPublisher {
    
    public void publish(PostCreatedEvent event);
    
}
