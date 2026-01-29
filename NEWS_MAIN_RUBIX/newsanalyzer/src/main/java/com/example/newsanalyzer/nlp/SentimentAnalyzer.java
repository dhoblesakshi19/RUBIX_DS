package com.example.newsanalyzer.nlp;

import org.springframework.stereotype.Component;

import com.example.newsanalyzer.model.SentimentResult;


@Component
public class SentimentAnalyzer {

    public SentimentResult analyze(String text) {

        if (text == null || text.isBlank()) {
            return new SentimentResult("Neutral", 0);
        }

        String lower = text.toLowerCase();
        int score = 0;

        String[] positive = {
            "growth", "gain", "profit", "success", "record",
            "rise", "surge", "strong", "boost", "expand",
            "overtakes", "largest", "launch", "hits", "breakthrough"
        };

        String[] negative = {
            "loss", "decline", "drop", "fall", "crash",
            "risk", "concern", "problem", "delay",
            "lawsuit", "ban", "cut", "slowdown"
        };

        for (String word : positive) {
            if (lower.contains(word)) score++;
        }

        for (String word : negative) {
            if (lower.contains(word)) score--;
        }

        String label =
                score > 0 ? "Positive" :
                score < 0 ? "Negative" :
                "Neutral";

        return new SentimentResult(label, score);
    }
}