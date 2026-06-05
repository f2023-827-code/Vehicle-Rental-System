package com.rental.system;

public class RentalTransaction {
    private static int counter = 1000;
    private String transId;
    private String vehicleId;
    private String customerName;
    private int days;
    private double total;
    private boolean returned;

    public RentalTransaction(Vehicle v, Customer c, int days) {
        this.transId = "R" + (++counter);
        this.vehicleId = v.getVehicleId();
        this.customerName = c.getName();
        this.days = days;
        this.total = v.calculateCost(days);
        this.returned = false;
        v.setAvailable(false);
        c.addRental(v.getVehicleId(), this.total);
    }

    public void returnVehicle(Vehicle v) {
        this.returned = true;
        v.setAvailable(true);
    }

    public String getTransId() { return transId; }
    public boolean isReturned() { return returned; }
    public double getTotal() { return total; }
    public String getVehicleId() { return vehicleId; }
    public String getCustomerName() { return customerName; }
    public int getDays() { return days; }
}