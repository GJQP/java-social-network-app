package com.socialnetwork.post;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class PostTest {
    
    @Test
    public void getTimelineMessage(){
        Post post = new Post("Good game though.");
        assertThat(post.getTimelineMessage())    
            .startsWith("Good game though.")
            .endsWith(" ago)");
    }
}
