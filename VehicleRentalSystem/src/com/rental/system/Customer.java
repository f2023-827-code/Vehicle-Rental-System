package com.rental.system;

import java.util.ArrayList;

public class Customer {
    private String id;
    private String name;
    private String phone;
    private ArrayList<String> history;
    private ArrayList<Double> amounts;

    public Customer(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.history = new ArrayList<>();
        this.amounts = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    public void addRental(String vehicleId, double amount) {
        history.add(vehicleId);
        amounts.add(amount);
    }

    public int getRentalCount() {
        return history.size();
    }

    public double getTotalSpent() {
        double total = 0;
        for (double a : amounts) {
            total = total + a;
        }
        return total;
    }

    public String getInfo() {
        String info = id + " | " + name + " | " + phone + " | Rentals: " + history.size() + " | Spent: Rs " + getTotalSpent();
        return info;
    }

    public String getHistory() {
        if (history.isEmpty()) {
            return "No rentals yet";
        }
        String result = "";
        for (int i = 0; i < history.size(); i++) {
            result = result + (i+1) + ". " + history.get(i) + " - Rs " + amounts.get(i) + "\n";
        }
        return result;
    }
}