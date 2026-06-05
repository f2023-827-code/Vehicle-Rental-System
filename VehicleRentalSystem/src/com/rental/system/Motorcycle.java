package com.rental.system;

public class Motorcycle extends Vehicle {
    private int engineCC;

    public Motorcycle(String id, String brand, String model, double price, int cc) {
        super(id, brand, model, price);
        this.engineCC = cc;
    }

    public String getInfo() {
        return "BIKE | " + vehicleId + " | " + brand + " " + model + " | " + engineCC + "cc | Rs " + pricePerDay + "/day | " + (available ? "Available" : "Rented");
    }
}