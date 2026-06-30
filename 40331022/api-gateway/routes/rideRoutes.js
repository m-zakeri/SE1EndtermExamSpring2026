const router = require('express').Router();

router.post('/request', (req, res) => {
    res.json({ message: 'Ride requested' });
});

router.put('/accept/:rideId', (req, res) => {
    res.json({ message: 'Ride accepted' });
});

module.exports = router;