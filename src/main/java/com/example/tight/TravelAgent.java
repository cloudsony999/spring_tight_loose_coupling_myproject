package com.example.tight;

public class TravelAgent {
    private Car car;
    private Bike bike;

    public TravelAgent(Car car) {
        this.car = car;
    }
    public TravelAgent(Bike bike) {
        this.bike = bike;
    }
    public void startJourney_Car()
    {
        this.car.move();
    }
    public void startJourney_Bike()
    {
        this.bike.move();
    }
}
