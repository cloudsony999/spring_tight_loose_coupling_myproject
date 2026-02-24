package com.example.tight;

public class Car {
    private String model;

    public Car(String model) {
        this.model = model;
    }

    public void move()
    {
        IO.println(this.model+" Car is Moving......");
    }
}
