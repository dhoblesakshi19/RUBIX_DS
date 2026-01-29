from flask import Flask, request, jsonify
from newspaper import Article
from textblob import TextBlob
from sklearn.feature_extraction.text import TfidfVectorizer
import nltk

nltk.download('punkt')

app = Flask(__name__)

def extract_keywords(text):
    vectorizer = TfidfVectorizer(stop_words="english", max_features=5)
    X = vectorizer.fit_transform([text])
    return vectorizer.get_feature_names_out().tolist()

@app.route("/process", methods=["POST"])
def process():
    data = request.json
    url = data.get("url")

    if not url:
        return jsonify({"success": False, "error": "No URL provided"})

    try:
        article = Article(url)
        article.download()
        article.parse()
        article.nlp()

        text = article.text
        summary = article.summary

        sentiment = TextBlob(text).sentiment.polarity
        label = "Positive" if sentiment > 0.1 else "Negative" if sentiment < -0.1 else "Neutral"

        keywords = extract_keywords(text)

        return jsonify({
            "success": True,
            "full_text": text[:5000],
            "summary": summary,
            "sentiment_score": sentiment,
            "sentiment_label": label,
            "keywords": keywords
        })

    except Exception as e:
        return jsonify({
            "success": False,
            "error": str(e)
        })

if __name__ == "__main__":
    app.run(port=5000)

