package strategies;

import models.Ride;

public class FixedPricing implements PricingStrategy {
    @Override
    public double calculateFare(Ride ride) {
        return 0.0; // Stub
    }
}