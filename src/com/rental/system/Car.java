package com.rental.system;

public class Car extends Vehicle {
    private int doors;
    private String fuel;

    public Car(String id, String brand, String model, double price, int doors, String fuel) {
        super(id, brand, model, price);
        this.doors = doors;
        this.fuel = fuel;
    }

    public String getInfo() {
        return "CAR | " + vehicleId + " | " + brand + " " + model + " | " + doors + " doors | " + fuel + " | Rs " + pricePerDay + "/day | " + (available ? "Available" : "Rented");
    }
}