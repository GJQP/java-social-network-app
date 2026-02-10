package com.socialnetwork.post;

import java.time.Duration;
import java.time.Instant;

public class Post implements TimelineInterface {

    private String message;
    private Instant publishedInstant;
    
    public Post(String message) {
        this.message = message;
        this.publishedInstant = Instant.now();
    }

    public static int compare(Post post1, Post post2) {
        return post2.publishedInstant.compareTo(post1.publishedInstant);
    }

    @Override
    public String getTimelineMessage() {
        return String.format("%s (%s)", message, getElapsedTime());
    }

    private String getElapsedTime() {
        Duration elapsedTime = Duration.between(publishedInstant, Instant.now());

        if (elapsedTime.getSeconds() == 1) return elapsedTime.getSeconds() + " second ago";
        if (elapsedTime.getSeconds() < 60) return elapsedTime.getSeconds() + " seconds ago";
        if (elapsedTime.toMinutes() == 1) return "1 minute ago";
        if (elapsedTime.toMinutes() < 60) return elapsedTime.toMinutes() + " minutes ago";
        if (elapsedTime.toHours() == 1) return "1 hour ago";
        if (elapsedTime.toHours() < 24) return elapsedTime.toHours() + " hours ago";
        if (elapsedTime.toDays() == 1) return "1 day ago";
        return elapsedTime.toDays() + " days ago";
    }

}
