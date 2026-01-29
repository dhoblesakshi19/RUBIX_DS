package com.example.newsanalyzer.model;

import java.util.List;

public class NewsArticle {

    private String title;
    private String link;
    private String content;
    private String publishedDate;

    private String summary;
    private String sentiment;
    private int sentimentScore;
    private List<String> keywords;

    public NewsArticle(String title,
                       String link,
                       String content,
                       String publishedDate) {
        this.title = title;
        this.link = link;
        this.content = content;
        this.publishedDate = publishedDate;
    }

    // getters
    public String getTitle() { return title; }
    public String getLink() { return link; }
    public String getContent() { return content; }
    public String getPublishedDate() { return publishedDate; }
    public String getSummary() { return summary; }
    public String getSentiment() { return sentiment; }
    public int getSentimentScore() { return sentimentScore; }
    public List<String> getKeywords() { return keywords; }

    // setters
    public void setSummary(String summary) { this.summary = summary; }
    public void setSentiment(String sentiment) { this.sentiment = sentiment; }
    public void setSentimentScore(int sentimentScore) { this.sentimentScore = sentimentScore; }
    public void setKeywords(List<String> keywords) { this.keywords = keywords; }
}
