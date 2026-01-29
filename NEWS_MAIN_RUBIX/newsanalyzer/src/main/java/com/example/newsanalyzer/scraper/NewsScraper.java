package com.example.newsanalyzer.scraper;

import java.net.URI;
import java.net.URL;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Component;

import com.example.newsanalyzer.model.NewsArticle;
import com.rometools.rome.feed.synd.SyndEntry;
import com.rometools.rome.feed.synd.SyndFeed;
import com.rometools.rome.io.SyndFeedInput;
import com.rometools.rome.io.XmlReader;

@Component
public class NewsScraper {

    public List<NewsArticle> scrape(String company, int days) {

        List<NewsArticle> list = new ArrayList<>();

        // Encode spaces properly for Google News
        String rss = "https://news.google.com/rss/search?q=" + company.replace(" ", "+");

        try {
            // Java 20+ safe URL creation
            URI uri = URI.create(rss);
            URL url = uri.toURL();

            SyndFeed feed = new SyndFeedInput()
                    .build(new XmlReader(url));

            LocalDate cutoff = LocalDate.now().minusDays(days);

            for (SyndEntry entry : feed.getEntries()) {

                if (entry.getPublishedDate() == null) continue;

                LocalDate published = entry.getPublishedDate()
                        .toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate();

                if (published.isBefore(cutoff)) continue;

                String content = "";

                // 1️⃣ Try RSS description first
                if (entry.getDescription() != null) {
                    content = Jsoup.parse(entry.getDescription().getValue()).text();
                }

                // 2️⃣ Try fetching real article page
                try {
                    Document doc = Jsoup.connect(entry.getLink())
                            .userAgent("Mozilla/5.0")
                            .timeout(8000)
                            .get();

                    String extracted = doc.select("p").text();

                    if (extracted.length() > 200) {
                        content = extracted;   // override only if we got real article
                    }
                } catch (Exception e) {
                    // ignore – RSS description is enough
                }

                list.add(new NewsArticle(
                        entry.getTitle(),
                        entry.getLink(),
                        content,
                        published.toString()
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
