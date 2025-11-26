package com.megamaker.myportalbackend.service;

import com.megamaker.myportalbackend.entity.Article;
import com.megamaker.myportalbackend.repository.NewsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class NewsService {
    private final NewsRepository newsRepository;

    public List<Article> getArticles() {
        return newsRepository.findAllByOrderByPublishDateDesc();
    }
}
