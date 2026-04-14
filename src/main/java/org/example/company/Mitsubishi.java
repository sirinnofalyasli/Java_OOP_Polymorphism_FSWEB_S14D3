package org.example.company;

public class Mitsubishi extends Car{
    public Mitsubishi(int cylinders, String name){
        super(cylinders, name);
    }

    public String startEngine(){
        System.out.println(getClass().getSimpleName());
        return "Mitsubishi engine is starting";
    }
    public String accelerate(){
        System.out.println(getClass().getSimpleName());
        return "Mitsubishi is accelerating";
    }
    public String brake(){
        System.out.println(getClass().getSimpleName());
        return "Mitsubishi is braking";
    }

}
