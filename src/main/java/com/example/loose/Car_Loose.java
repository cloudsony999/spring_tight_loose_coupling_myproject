package com.example.loose;

public class Car_Loose implements Vehicle {
    @Override
    public void move() {
        IO.println("Loose coupling Car is moving....");
    }
}
