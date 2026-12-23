package com.jamesmain.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ArticleUser(
        int id,
        String username,
        String about,
        int submitted,
        @JsonProperty("updated_at") String updatedAt,
        @JsonProperty("submission_count") int submissionCount,
        @JsonProperty("comment_count") int commentCount,
        @JsonProperty("created_at") long createdAt
) {}