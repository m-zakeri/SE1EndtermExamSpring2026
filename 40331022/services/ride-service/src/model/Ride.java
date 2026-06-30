package models;

import strategies.PricingStrategy;

public class Ride {
    private String rideId;
    private RideState state;
    private double fare;
    private PricingStrategy pricingStrategy;

    public void setState(RideState newState) {
        this.state = newState;
    }

    public void requestRide() {
        // Stub
    }

    public void acceptRide() {
        // Stub
    }

    public void startRide() {
        // Stub
    }

    public void completeRide() {
        // Stub
    }

    public double calculateFare() {
        return pricingStrategy.calculateFare(this);
    }
}