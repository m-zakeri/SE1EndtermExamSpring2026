// routes/authRoutes.js
const router = require('express').Router();

router.post('/register', (req, res) => {
    // Stub
    res.json({ message: 'User registered' });
});

router.post('/login', (req, res) => {
    // Stub
    res.json({ token: 'jwt_token_here' });
});

module.exports = router;