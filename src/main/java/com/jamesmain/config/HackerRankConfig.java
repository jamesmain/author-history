package com.jamesmain.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "json-mock-hacker-rank")
public class HackerRankConfig {
    private String baseUrl;
    private String articleUsersUri;
    private String articlesUri;

    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public String getArticleUsersUri() {
        return articleUsersUri;
    }

    public void setArticleUsersUri(String articleUsersUri) {
        this.articleUsersUri = articleUsersUri;
    }

    public String getArticlesUri() {
        return articlesUri;
    }

    public void setArticlesUri(String articlesUri) {
        this.articlesUri = articlesUri;
    }
}
