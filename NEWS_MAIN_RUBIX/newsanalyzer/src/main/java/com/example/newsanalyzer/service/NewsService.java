package com.example.newsanalyzer.service;

import com.example.newsanalyzer.model.NewsArticle;
import com.example.newsanalyzer.model.NewsResponse;
import com.example.newsanalyzer.model.SentimentResult;
import com.example.newsanalyzer.scraper.NewsScraper;
import com.example.newsanalyzer.nlp.TextSummarizer;
import com.example.newsanalyzer.nlp.SentimentAnalyzer;
import org.springframework.stereotype.Service;
import com.example.newsanalyzer.nlp.KeywordExtractor;


import java.util.ArrayList;
import java.util.List;

@Service
public class NewsService {

    private final NewsScraper scraper;
    private final TextSummarizer summarizer;
    private final SentimentAnalyzer sentimentAnalyzer;
    private final KeywordExtractor keywordExtractor;


    public NewsService(NewsScraper scraper,
                       TextSummarizer summarizer,
                       SentimentAnalyzer sentimentAnalyzer,
                       KeywordExtractor keywordExtractor) {
        this.scraper = scraper;
        this.summarizer = summarizer;
        this.sentimentAnalyzer = sentimentAnalyzer;
        this.keywordExtractor = keywordExtractor;
    }

    public List<NewsResponse> getNews(String company, int days) {

        List<NewsArticle> articles = scraper.scrape(company, days);
        List<NewsResponse> responseList = new ArrayList<>();

        for (NewsArticle article : articles) {

            String content = article.getContent();

            String summary = summarizer.summarize(content);

            SentimentResult result = sentimentAnalyzer.analyze(content);
            List<String> keywords = keywordExtractor.extract(content);

            responseList.add(new NewsResponse(
                    article.getTitle(),
                    article.getLink(),
                    summary,
                    result.getLabel(),
                    result.getScore(),
                    article.getPublishedDate(),
                    keywords
            ));
        }

        return responseList;
    }
}
