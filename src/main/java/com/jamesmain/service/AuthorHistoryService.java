package com.jamesmain.service;

import com.jamesmain.model.dto.ArticleResponse;
import com.jamesmain.model.dto.ArticleUser;
import com.jamesmain.model.dto.ArticleUserResponse;
import com.jamesmain.service.client.HackerRankService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AuthorHistoryService {

    private final HackerRankService hackerRankService;

    public AuthorHistoryService(HackerRankService hackerRankService) {
        this.hackerRankService = hackerRankService;
    }

    public List<String> getAuthorHistory(String author, Integer page) {
        // 1. Initialize the history array to store a list of string elements.
        List<String> history = new ArrayList<>();

        // 2. Query https://jsonmock.hackerrank.com/api/article_users?username=<authorName>
        // (replace <authorName>) to retrieve author information in the data field.
        ArticleUserResponse articleUserResponse = hackerRankService.getUserByUsername(author);

        // 3. Store the value of the about field from the query response.
        // If the about field is empty or null, do not store a value for this item.
        String about = Optional.ofNullable(articleUserResponse)
                .map(ArticleUserResponse::data)
                .flatMap(list -> list.stream().findFirst())
                .map(ArticleUser::about)
                .orElse(null);

        Optional.ofNullable(about)
                .filter(a -> !a.isEmpty())
                .ifPresent(a -> Optional.ofNullable(page)
                        .map(p -> {
                            // 4. Query https://jsonmock.hackerrank.com/api/articles?author=<authorName>
                            // (replace <authorName>), to retrieve the list of author's articles in the data field.
                            ArticleResponse articleResponse = hackerRankService.getArticlesPage(author, page);

                            // 5. Add the title from each record returned in the data field to the history array.
                            //If the title field is null or empty then use the story_title to add in the history array.
                            //If the title and story_title fields are null or empty then ignore the record to add in the history array.
                            Optional.ofNullable(articleResponse)
                                    .map(ArticleResponse::data)
                                    .orElseGet(Collections::emptyList)
                                    .stream()
                                    .filter(Objects::nonNull)
                                    .map(article -> Optional.ofNullable(article.title())
                                            .filter(title -> !title.isEmpty())
                                            .orElseGet(() -> Optional.ofNullable(article.storyTitle())
                                                    .filter(storyTitle -> !storyTitle.isEmpty())
                                                    .orElse(null)))
                                    .filter(Objects::nonNull)
                                    .forEach(history::add);
                            return null;
                        })
                        .orElseGet(() -> {
                            // 6. Based on the total_pages count, fetch all the data (pagination),
                            // and repeat steps 4 and 5.
                            Optional.ofNullable(hackerRankService.getAllArticlesByAuthor(author))
                                    .orElseGet(Collections::emptyList)
                                    .stream()
                                    .filter(Objects::nonNull)
                                    .map(article -> Optional.ofNullable(article.title())
                                            .filter(title -> !title.isEmpty())
                                            .or(() -> Optional.ofNullable(article.storyTitle())
                                                    .filter(storyTitle -> !storyTitle.isEmpty()))
                                            .orElse(null))
                                    .filter(Objects::nonNull)
                                    .forEach(history::add);
                            return null;
                        })
                );
        // 7. Return the history array.
        return history;
    }
}
