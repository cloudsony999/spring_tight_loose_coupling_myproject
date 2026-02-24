package com.example.loose;

public class TravelAgentLoose {
    private Vehicle vehicle;

    public TravelAgentLoose(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void startJourney() {
        this.vehicle.move();
    }
}
