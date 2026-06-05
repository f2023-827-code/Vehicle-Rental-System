package com.rental.system;

public class Vehicle {
    protected String vehicleId;
    protected String brand;
    protected String model;
    protected double pricePerDay;
    protected boolean available;

    public Vehicle(String vehicleId, String brand, String model, double price) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.pricePerDay = price;
        this.available = true;
    }

    public String getVehicleId() { return vehicleId; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getPrice() { return pricePerDay; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) { this.available = available; }

    public double calculateCost(int days) {
        return pricePerDay * days;
    }

    public String getInfo() {
        return vehicleId + " | " + brand + " " + model + " | Rs " + pricePerDay + "/day | " + (available ? "Available" : "Rented");
    }
}