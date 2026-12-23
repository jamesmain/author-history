package com.jamesmain.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record ArticleResponse(
        int page,
        @JsonProperty("per_page") int perPage,
        int total,
        @JsonProperty("total_pages") int totalPages,
        List<Article> data
) {}
