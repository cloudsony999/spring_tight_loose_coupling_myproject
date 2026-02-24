package com.example.loose;

public class Bike_Loose implements Vehicle {
    @Override
    public void move() {
        IO.println("Loose coupling Bike is moving....");
    }
}
