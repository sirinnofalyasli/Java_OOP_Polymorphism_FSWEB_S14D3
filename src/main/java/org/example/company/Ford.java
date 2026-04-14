package org.example.company;

public class Ford extends Car{

    public Ford(int cylinders, String name){
        super(cylinders, name);
    }

    public String startEngine(){
        System.out.println(getClass().getSimpleName());
        return "Ford engine is starting";
    }
    public String accelerate(){
        System.out.println(getClass().getSimpleName());
        return "Ford is accelerating";
    }
    public String brake(){
        System.out.println(getClass().getSimpleName());
        return "Ford is braking";
    }
}


