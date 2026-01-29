package com.example.newsanalyzer.model;

import java.util.List;

public class NewsResponse {

    private String headline;
    private String link;
    private String summary;
    private String sentiment;
    private int sentimentScore;
    private String publishedDate;
    private List<String> keywords;

    public NewsResponse(String headline,
                        String link,
                        String summary,
                        String sentiment,
                        int sentimentScore,
                        String publishedDate,List<String> keywords) {
        this.headline = headline;
        this.link = link;
        this.summary = summary;
        this.sentiment = sentiment;
        this.sentimentScore = sentimentScore;
        this.publishedDate = publishedDate;
        this.keywords = keywords;
    }

    public String getHeadline() { return headline; }
    public String getLink() { return link; }
    public String getSummary() { return summary; }
    public String getSentiment() { return sentiment; }
    public int getSentimentScore() { return sentimentScore; }
    public String getPublishedDate() { return publishedDate; }
    public List<String> getKeywords() {return keywords;}

}
