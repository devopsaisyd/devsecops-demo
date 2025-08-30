from flask import Flask, request, jsonify
import yaml  # Intentionally unsafe usage for demo (Bandit B506)

app = Flask(__name__)

@app.get("/")
def hello():
    return {"ok": True, "service": "flask-demo"}

# Intentionally vulnerable endpoint for demo only (DO NOT USE IN PROD)
@app.get("/vuln")
def vuln():
    payload = request.args.get("p", "name: demo")  # untrusted input
    try:
        # yaml.load with yaml.Loader is unsafe (Bandit should flag B506)
        obj = yaml.load(payload, Loader=yaml.Loader)
        return jsonify({"parsed": str(obj)})
    except Exception as e:
        return jsonify({"error": str(e)}), 400

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000)
