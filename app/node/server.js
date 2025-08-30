const express = require('express'); const app = express();

app.get('/', (_req, res) => res.json({ ok: true, service: 'node-demo' }));

// Intentionally risky pattern for demo only (avoid in real apps)
app.get('/vuln', (req, res) => {
  const _x = req.query.x || 'demo';
  // eslint-disable-next-line no-eval
  try { eval('var y = "' + _x + '";'); } catch(e) {}
  res.json({ ok: true, note: 'vuln endpoint for demo only' });
});

app.listen(5000, () => console.log('listening on 5000'));
