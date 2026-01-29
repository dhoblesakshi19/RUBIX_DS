package com.example.newsanalyzer.nlp;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
public class KeywordExtractor {

    private static final Set<String> STOP_WORDS = Set.of(
            "the","is","are","a","an","of","to","in","on","for","and","or","with",
            "that","this","as","by","at","from","it","be","was","were","will",
            "has","have","had","but","not","they","their","its","we","you"
    );

    public List<String> extract(String text) {
        if (text == null || text.isBlank()) return List.of();

        Map<String, Integer> freq = new HashMap<>();

        String[] words = text.toLowerCase()
                .replaceAll("[^a-z ]", "")
                .split("\\s+");

        for (String w : words) {
            if (w.length() < 3) continue;
            if (STOP_WORDS.contains(w)) continue;

            freq.put(w, freq.getOrDefault(w, 0) + 1);
        }

        return freq.entrySet()
                .stream()
                .sorted((a,b) -> b.getValue() - a.getValue())
                .limit(8)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}
