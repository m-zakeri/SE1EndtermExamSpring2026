// app.js
const express = require('express');
const app = express();

app.use('/api/users', require('./routes/authRoutes'));
app.use('/api/rides', require('./routes/rideRoutes'));
app.use('/api/payments', require('./routes/paymentRoutes'));

app.listen(3000, () => {
    console.log('API Gateway running on port 3000');
});