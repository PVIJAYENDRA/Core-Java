
package com.langfundamentals.constructors;

class Vehicle {
    String type;

    Vehicle(String type) {
        System.out.println("One-arg constructor called from Vehicle");
        this.type = type;
    }
}

class BaseCar extends Vehicle {
    String model;
    double price;

    BaseCar(String type, String model, double price) {
        super(type); // Must be the first statement
        System.out.println("Three-arg constructor called from BaseCar");

        this.model = model;
        this.price = price;
    }
}

class ElectricCar extends BaseCar {
    double batteryCapacity;

    ElectricCar(String type, String model, double price,
                double batteryCapacity) {

        super(type, model, price);
        System.out.println("Four-arg constructor called from ElectricCar");

        this.batteryCapacity = batteryCapacity;
    }

    void electricCarInfo() {
        System.out.println("*****************************************");
        System.out.println("Car Type : " + type);
        System.out.println("Model Of Car : " + model);
        System.out.println("Price of the Car : " + price);
        System.out.println("Battery Capacity : " + batteryCapacity);
    }

    public static void main(String[] args) {
        ElectricCar e1 =
            new ElectricCar("SUV", "MG", 1900000.0, 69.2);

        e1.electricCarInfo();
    }
}
