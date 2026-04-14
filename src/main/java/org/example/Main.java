package org.example;

import org.example.arge.ElectricCar;
import org.example.arge.GasPoweredCar;
import org.example.arge.HybridCar;

public class Main {

    public static void main(String[] args) {
        GasPoweredCar gasPoweredCar = new GasPoweredCar("GasPoweredCar", "Yakıtlı Araç",
                1.50, 4);
        System.out.println(gasPoweredCar.startEngine());
        System.out.println(gasPoweredCar.drive());

        ElectricCar electricCar = new ElectricCar("Electric Car", "Elektrikli Araç",
                20.000, 75);
        System.out.println(electricCar.startEngine());
        System.out.println(electricCar.drive());

        HybridCar hybridCar = new HybridCar("Hybrid Car", "Hibrit Araç",
                2, 4, 75);
        System.out.println(hybridCar.startEngine());
        System.out.println(hybridCar.drive());


    }
}