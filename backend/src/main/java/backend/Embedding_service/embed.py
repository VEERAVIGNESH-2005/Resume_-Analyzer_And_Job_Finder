from sentence_transformers import SentenceTransformer
from flask import Flask, request, jsonify

app = Flask(__name__)

model = SentenceTransformer("all-MiniLM-L6-v2")

@app.route("/embed", methods=["POST"])
def embed():
    data = request.json
    text = data.get("text")

    if not text:
        return jsonify({"error": "Text is required"}), 400

    embedding = model.encode(text).tolist()

    return jsonify({
        "embedding": embedding
    })

if __name__ == "__main__":
    app.run(port=5001)
