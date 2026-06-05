package com.rental.system;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class RentalSystem extends JFrame {
    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private ArrayList<Customer> customers = new ArrayList<>();
    private ArrayList<RentalTransaction> transactions = new ArrayList<>();
    private JTextArea displayArea;
    private boolean isLoggedIn = false;

    public RentalSystem() {
        setTitle("Pakistani Vehicle Rental System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        loadData();
        showLoginScreen();
    }

    private void showLoginScreen() {
        JPanel loginPanel = new JPanel();
        loginPanel.setLayout(new GridLayout(5, 2, 10, 10));

        JLabel titleLabel = new JLabel("VEHICLE RENTAL SYSTEM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField();
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();
        JButton loginButton = new JButton("LOGIN");
        JButton exitButton = new JButton("EXIT");

        loginPanel.add(titleLabel);
        loginPanel.add(new JLabel());
        loginPanel.add(userLabel);
        loginPanel.add(userField);
        loginPanel.add(passLabel);
        loginPanel.add(passField);
        loginPanel.add(loginButton);
        loginPanel.add(exitButton);

        loginButton.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (username.equals("admin") && password.equals("admin123")) {
                isLoggedIn = true;
                getContentPane().removeAll();
                showMainScreen();
                revalidate();
                repaint();
            } else {
                JOptionPane.showMessageDialog(this, "Wrong username or password");
            }
        });

        exitButton.addActionListener(e -> System.exit(0));

        add(loginPanel);
    }

    private void showMainScreen() {
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(2, 5, 10, 10));

        JButton btnView = new JButton("View All Vehicles");
        JButton btnRent = new JButton("Rent Vehicle");
        JButton btnReturn = new JButton("Return Vehicle");
        JButton btnReport = new JButton("Full Report");
        JButton btnSearch = new JButton("Search Vehicle");
        JButton btnAddCustomer = new JButton("New Customer");
        JButton btnCustomerInfo = new JButton("Customer Info");
        JButton btnRevenue = new JButton("Revenue Report");
        JButton btnAvailable = new JButton("Available Only");
        JButton btnLogout = new JButton("Logout");

        topPanel.add(btnView);
        topPanel.add(btnRent);
        topPanel.add(btnReturn);
        topPanel.add(btnReport);
        topPanel.add(btnSearch);
        topPanel.add(btnAddCustomer);
        topPanel.add(btnCustomerInfo);
        topPanel.add(btnRevenue);
        topPanel.add(btnAvailable);
        topPanel.add(btnLogout);

        displayArea = new JTextArea();
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(displayArea);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        btnView.addActionListener(e -> showAllVehicles());
        btnRent.addActionListener(e -> rentVehicle());
        btnReturn.addActionListener(e -> returnVehicle());
        btnReport.addActionListener(e -> fullReport());
        btnSearch.addActionListener(e -> searchVehicle());
        btnAddCustomer.addActionListener(e -> addCustomer());
        btnCustomerInfo.addActionListener(e -> customerInfo());
        btnRevenue.addActionListener(e -> revenueReport());
        btnAvailable.addActionListener(e -> showAvailableOnly());
        btnLogout.addActionListener(e -> logout());
    }

    private void logout() {
        getContentPane().removeAll();
        isLoggedIn = false;
        showLoginScreen();
        revalidate();
        repaint();
    }

    private void loadData() {
        vehicles.add(new Car("C01", "Suzuki", "Mehran", 2500, 4, "Petrol"));
        vehicles.add(new Car("C02", "Suzuki", "Cultus", 3500, 4, "Petrol"));
        vehicles.add(new Car("C03", "Suzuki", "Wagon R", 4000, 4, "Petrol"));
        vehicles.add(new Car("C04", "Suzuki", "Swift", 5000, 4, "Petrol"));
        vehicles.add(new Car("C05", "Toyota", "Corolla", 7000, 4, "Petrol"));
        vehicles.add(new Car("C06", "Toyota", "Yaris", 6000, 4, "Petrol"));
        vehicles.add(new Car("C07", "Honda", "Civic", 9000, 4, "Petrol"));
        vehicles.add(new Car("C08", "Honda", "City", 7000, 4, "Petrol"));
        vehicles.add(new Car("C09", "KIA", "Sportage", 12000, 4, "Petrol"));
        vehicles.add(new Car("C10", "Hyundai", "Tucson", 11000, 4, "Petrol"));

        vehicles.add(new Motorcycle("M01", "Honda", "CD 70", 500, 70));
        vehicles.add(new Motorcycle("M02", "Honda", "CG 125", 800, 125));
        vehicles.add(new Motorcycle("M03", "Honda", "CB 150F", 1200, 150));
        vehicles.add(new Motorcycle("M04", "Suzuki", "GS 150", 1000, 150));
        vehicles.add(new Motorcycle("M05", "Yamaha", "YB 125Z", 900, 125));
        vehicles.add(new Motorcycle("M06", "United", "US 150", 700, 150));

        customers.add(new Customer("CUST01", "Ahmed Raza", "03001234567"));
        customers.add(new Customer("CUST02", "Fatima Khan", "03019876543"));
        customers.add(new Customer("CUST03", "Bilal Ahmed", "03151234567"));
        customers.add(new Customer("CUST04", "Sadia Malik", "03331234567"));
        customers.add(new Customer("CUST05", "Usman Chaudhry", "03024567890"));
    }

    private void showAllVehicles() {
        displayArea.setText("");
        displayArea.append("COMPLETE VEHICLE INVENTORY\n\n");
        for (Vehicle v : vehicles) {
            displayArea.append(v.getInfo() + "\n");
        }
        displayArea.append("\nTotal Vehicles: " + vehicles.size());
    }

    private void showAvailableOnly() {
        displayArea.setText("");
        displayArea.append("AVAILABLE VEHICLES FOR RENTAL\n\n");
        int count = 0;
        for (Vehicle v : vehicles) {
            if (v.isAvailable()) {
                displayArea.append(v.getInfo() + "\n");
                count++;
            }
        }
        displayArea.append("\nTotal Available: " + count + " out of " + vehicles.size());
    }

    private void searchVehicle() {
        String keyword = JOptionPane.showInputDialog("Enter brand or model:");
        if (keyword == null) return;

        displayArea.setText("");
        displayArea.append("SEARCH RESULTS FOR: " + keyword.toUpperCase() + "\n\n");

        boolean found = false;
        for (Vehicle v : vehicles) {
            if (v.getBrand().toLowerCase().contains(keyword.toLowerCase()) ||
                    v.getModel().toLowerCase().contains(keyword.toLowerCase())) {
                displayArea.append(v.getInfo() + "\n");
                found = true;
            }
        }

        if (!found) {
            displayArea.append("No vehicles found matching '" + keyword + "'");
        }
    }

    private void rentVehicle() {
        showAvailableOnly();

        String vid = JOptionPane.showInputDialog("Enter Vehicle ID:");
        if (vid == null) return;

        Vehicle selectedV = null;
        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equalsIgnoreCase(vid) && v.isAvailable()) {
                selectedV = v;
                break;
            }
        }

        if (selectedV == null) {
            JOptionPane.showMessageDialog(this, "Invalid ID or vehicle not available");
            return;
        }

        String cid = JOptionPane.showInputDialog("Enter Customer ID:");
        if (cid == null) return;

        Customer selectedC = null;
        for (Customer c : customers) {
            if (c.getId().equalsIgnoreCase(cid)) {
                selectedC = c;
                break;
            }
        }

        if (selectedC == null) {
            JOptionPane.showMessageDialog(this, "Customer not found. Please register first.");
            return;
        }

        String daysStr = JOptionPane.showInputDialog("Enter number of days:");
        if (daysStr == null) return;

        try {
            int days = Integer.parseInt(daysStr);
            double total = selectedV.getPrice() * days;

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Customer: " + selectedC.getName() + "\n" +
                            "Vehicle: " + selectedV.getBrand() + " " + selectedV.getModel() + "\n" +
                            "Days: " + days + "\n" +
                            "Total Amount: Rs " + total + "\n\n" +
                            "Confirm rental?",
                    "Confirm Rental", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                RentalTransaction rt = new RentalTransaction(selectedV, selectedC, days);
                transactions.add(rt);

                JOptionPane.showMessageDialog(this,
                        "RENTAL SUCCESSFUL\n\n" +
                                "Transaction ID: " + rt.getTransId() + "\n" +
                                "Vehicle: " + selectedV.getBrand() + " " + selectedV.getModel() + "\n" +
                                "Customer: " + selectedC.getName() + "\n" +
                                "Days: " + days + "\n" +
                                "Total: Rs " + total);

                showAvailableOnly();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid number of days");
        }
    }

    private void returnVehicle() {
        String vid = JOptionPane.showInputDialog("Enter Vehicle ID to return:");
        if (vid == null) return;

        for (RentalTransaction t : transactions) {
            if (!t.isReturned() && t.getVehicleId().equalsIgnoreCase(vid)) {
                for (Vehicle v : vehicles) {
                    if (v.getVehicleId().equalsIgnoreCase(vid)) {
                        t.returnVehicle(v);
                        break;
                    }
                }
                JOptionPane.showMessageDialog(this, "Vehicle returned successfully");
                showAvailableOnly();
                return;
            }
        }

        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equalsIgnoreCase(vid) && !v.isAvailable()) {
                v.setAvailable(true);
                JOptionPane.showMessageDialog(this, "Vehicle returned successfully");
                showAvailableOnly();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Vehicle not found or already returned");
    }

    private void addCustomer() {
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();

        Object[] fields = {
                "Customer ID (e.g., CUST06):", idField,
                "Full Name:", nameField,
                "Phone Number:", phoneField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Register New Customer", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            Customer newC = new Customer(
                    idField.getText(), nameField.getText(), phoneField.getText()
            );
            customers.add(newC);
            JOptionPane.showMessageDialog(this, "Customer registered successfully\nID: " + newC.getId());
        }
    }

    private void customerInfo() {
        String cid = JOptionPane.showInputDialog("Enter Customer ID:");
        if (cid == null) return;

        for (Customer c : customers) {
            if (c.getId().equalsIgnoreCase(cid)) {
                displayArea.setText("");
                displayArea.append("CUSTOMER DETAILS\n\n");
                displayArea.append(c.getInfo() + "\n\n");
                displayArea.append("RENTAL HISTORY\n");
                displayArea.append(c.getHistory());
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Customer not found");
    }

    private void revenueReport() {
        double totalRevenue = 0;
        int completedRentals = 0;
        int activeRentals = 0;

        for (RentalTransaction t : transactions) {
            totalRevenue = totalRevenue + t.getTotal();
            if (t.isReturned()) {
                completedRentals++;
            } else {
                activeRentals++;
            }
        }

        displayArea.setText("");
        displayArea.append("REVENUE REPORT\n\n");
        displayArea.append("Total Transactions: " + transactions.size() + "\n");
        displayArea.append("Completed Rentals: " + completedRentals + "\n");
        displayArea.append("Active Rentals: " + activeRentals + "\n");
        displayArea.append("Total Revenue: Rs " + totalRevenue + "\n");

        if (transactions.size() > 0) {
            displayArea.append("Average per Rental: Rs " + (totalRevenue / transactions.size()) + "\n");
        }
    }

    private void fullReport() {
        int totalV = vehicles.size();
        int availableV = 0;
        int totalC = customers.size();
        int totalR = transactions.size();
        double totalRevenue = 0;

        for (Vehicle v : vehicles) {
            if (v.isAvailable()) availableV++;
        }

        for (RentalTransaction t : transactions) {
            totalRevenue = totalRevenue + t.getTotal();
        }

        int carCount = 0;
        int bikeCount = 0;
        for (Vehicle v : vehicles) {
            if (v instanceof Car) carCount++;
            else bikeCount++;
        }

        displayArea.setText("");
        displayArea.append("SYSTEM REPORT\n\n");
        displayArea.append("VEHICLE STATISTICS\n");
        displayArea.append("Total Vehicles: " + totalV + "\n");
        displayArea.append("Cars: " + carCount + "\n");
        displayArea.append("Bikes: " + bikeCount + "\n");
        displayArea.append("Available: " + availableV + "\n");
        displayArea.append("Rented: " + (totalV - availableV) + "\n\n");

        displayArea.append("CUSTOMER STATISTICS\n");
        displayArea.append("Registered Customers: " + totalC + "\n\n");

        displayArea.append("RENTAL STATISTICS\n");
        displayArea.append("Total Transactions: " + totalR + "\n");
        displayArea.append("Total Revenue: Rs " + totalRevenue + "\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new RentalSystem().setVisible(true);
        });
    }
}