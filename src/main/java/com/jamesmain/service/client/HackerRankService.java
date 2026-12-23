package com.jamesmain.service.client;

import com.jamesmain.config.HackerRankConfig;
import com.jamesmain.model.dto.Article;
import com.jamesmain.model.dto.ArticleResponse;
import com.jamesmain.model.dto.ArticleUserResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

@Service
public class HackerRankService {

    private final HackerRankConfig hackerRankConfig;
    private final RestClient restClient;

    public HackerRankService(HackerRankConfig hackerRankConfig, RestClient restClient) {
        this.hackerRankConfig = hackerRankConfig;
        this.restClient = restClient;
    }

    public ArticleUserResponse getUserByUsername(String authorName) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(hackerRankConfig.getArticleUsersUri())
                        .queryParam("username", authorName)
                        .build())
                .retrieve()
                .body(ArticleUserResponse.class);
    }

    // Fetch a single page
    public ArticleResponse getArticlesPage(String authorName, int page) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(hackerRankConfig.getArticlesUri())
                        .queryParam("author", authorName)
                        .queryParam("page", page)
                        .build())
                .retrieve()
                .body(ArticleResponse.class);
    }

    // Fetch all articles across all pages
    public List<Article> getAllArticlesByAuthor(String authorName) {
        List<Article> allArticles = new ArrayList<>();
        int currentPage = 1;
        int totalPages;

        do {
            ArticleResponse response = getArticlesPage(authorName, currentPage);
            if (response != null && response.data() != null) {
                allArticles.addAll(response.data());
                totalPages = response.totalPages();
            } else {
                break;
            }
            currentPage++;
        } while (currentPage <= totalPages);

        return allArticles;
    }
}
