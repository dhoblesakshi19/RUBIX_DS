package com.example.newsanalyzer.nlp;

import org.springframework.stereotype.Component;

@Component
public class TextSummarizer {

   public String summarize(String text) {

    if (text == null || text.trim().length() < 50) {
        return "Summary not available";
    }

    String[] sentences = text.split("(?<=[.!?])\\s+");

    if (sentences.length <= 2) {
        return text.trim();
    }

    return sentences[0] + " " + sentences[1] + " " + sentences[2];
}

}
