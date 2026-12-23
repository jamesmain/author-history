package com.jamesmain.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Article(
        String title,
        String url,
        String author,
        @JsonProperty("num_comments") Integer numComments,
        @JsonProperty("story_id") Integer storyId,
        @JsonProperty("story_title") String storyTitle,
        @JsonProperty("story_url") String storyUrl,
        @JsonProperty("parent_id") Integer parentId,
        @JsonProperty("created_at") Long createdAt
) {}