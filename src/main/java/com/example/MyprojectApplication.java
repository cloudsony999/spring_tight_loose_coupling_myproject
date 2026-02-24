package com.example;

import com.example.loose.Bike_Loose;
import com.example.loose.Car_Loose;
import com.example.loose.Cycle_Loose;
import com.example.loose.TravelAgentLoose;
import com.example.tight.Bike;
import com.example.tight.Car;

import com.example.tight.Cycle;
import com.example.tight.TravelAgent;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyprojectApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyprojectApplication.class, args);
        IO.println("Hello World! "+Thread.currentThread().getName());
        sep();
        TravelAgent tr=new TravelAgent(new Car("Audi"));
        tr.startJourney_Car();
        sep();
        TravelAgent tr2=new TravelAgent(new Bike());
        tr2.startJourney_Bike();
        sep();
        //LOOSE COPUPLING
        sep();

        TravelAgentLoose tl=new TravelAgentLoose(new Car_Loose());
        tl.startJourney();
        sep();
        tl=new TravelAgentLoose(new Bike_Loose());
        tl.startJourney();
        sep();
        tl=new TravelAgentLoose(new Cycle_Loose());
        tl.startJourney();
        sep();
    }
    static  void sep()
    {
        IO.println("*".repeat(60));
    }

}
