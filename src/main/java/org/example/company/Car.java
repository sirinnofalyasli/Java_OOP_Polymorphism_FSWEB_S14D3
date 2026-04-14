package org.example.company;

public class Car {
    private boolean engine= true;
    private int cylinders;
    private String name;
    private int wheels = 4;

    public Car(int Cylinders, String name) {
        this.cylinders = Cylinders;
        this.name = name;
    }

    public int getCylinders() {
        return cylinders;
    }
    public String getName() {
        return name;
    }
    @Override
    public String toString(){
        return "Car{" +
                "engine= " + engine +
                ", cylinders= " + cylinders +
                ", name= " + name +
                ", wheels= " + wheels +
                "}";
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj == null) return false;
        if(getClass() != obj.getClass()) return false;

        Car other = (Car) obj;

        return this.cylinders == other.cylinders &&
                java.util.Objects.equals(this.name, other.name);
    }

    public String startEngine(){
        System.out.println(getClass().getSimpleName());
        return "the car's engine is starting";
    }
    public String accelerate(){
        System.out.println(getClass().getSimpleName());
        return "the car is accelerating";
    }
    public String brake(){
        System.out.println(getClass().getSimpleName());
        return  "the car is braking";
    }

}
