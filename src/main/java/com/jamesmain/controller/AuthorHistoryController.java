package com.jamesmain.controller;

import com.jamesmain.service.AuthorHistoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AuthorHistoryController {

    private final AuthorHistoryService authorHistoryService;

    public AuthorHistoryController(AuthorHistoryService authorHistoryService) {
        this.authorHistoryService = authorHistoryService;
    }

    @GetMapping("/author/history")
    public ResponseEntity<List<String>> getAuthorHistory(@RequestParam String author,
                                                         @RequestParam(required = false) Integer page) {
        return ResponseEntity.ok(authorHistoryService.getAuthorHistory(author, page));
    }
}
