package com.example.newsanalyzer.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.newsanalyzer.model.NewsResponse;
import com.example.newsanalyzer.service.NewsService;

@RestController
@RequestMapping("/news")
public class NewsController {

    private final NewsService service;

    public NewsController(NewsService service) {
        this.service = service;
    }

    @GetMapping
    public List<NewsResponse> getNews(
            @RequestParam String company,
            @RequestParam int days) {

        return service.getNews(company, days);
    }
}