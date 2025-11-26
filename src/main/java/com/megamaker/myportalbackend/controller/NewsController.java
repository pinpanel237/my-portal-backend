package com.megamaker.myportalbackend.controller;

import com.megamaker.myportalbackend.entity.Article;
import com.megamaker.myportalbackend.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/news")
@RequiredArgsConstructor
@RestController
public class NewsController {
    private final NewsService newsService;

    @GetMapping
    public List<Article> getNewsList() {
        return newsService.getArticles();
    }
}
