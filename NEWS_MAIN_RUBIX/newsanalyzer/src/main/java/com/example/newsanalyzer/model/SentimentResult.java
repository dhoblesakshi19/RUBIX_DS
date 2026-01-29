package com.example.newsanalyzer.model;

public class SentimentResult {
     private String label;
    private int score;

    public SentimentResult(String label, int score) {
        this.label = label;
        this.score = score;
    }

    public String getLabel() {
        return label;
    }

    public int getScore() {
        return score;
    }
}
