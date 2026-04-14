package org.example.arge;

import org.example.company.Car;

public class CarSkeleton {
    private String name;
    private String description;

    public CarSkeleton() {

    }

    public CarSkeleton(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }


    public String startEngine() {
        System.out.println(getClass().getSimpleName());
        return "the car is starting";

    }

    public String drive() {
        System.out.println(getClass().getSimpleName());
        return runEngine();

    }

    protected String runEngine() {
        System.out.println(getClass().getSimpleName());
        return "the engine is running";
    }
}

