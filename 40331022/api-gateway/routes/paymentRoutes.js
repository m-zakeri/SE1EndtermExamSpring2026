const router = require('express').Router();

router.post('/crypto', (req, res) => {
    res.json({ message: 'Crypto payment processed' });
});

module.exports = router;