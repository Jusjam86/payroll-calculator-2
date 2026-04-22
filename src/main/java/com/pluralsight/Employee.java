package com.pluralsight;

public class Employee {

    // Instance variables
    private int id;
    private String name;
    private double hoursWorked;
    private double payRate;

    // Constructor
    public Employee(int id, String name, double hoursWorked, double payRate) {
        this.id = id;
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.payRate = payRate;

    }

    // Getters & Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public double getHoursWorked(){
        return hoursWorked;
    }
    public void setHoursWorked(double hoursWorked){
        this.hoursWorked = hoursWorked;
    }
    public double getPayRate(){
        return payRate;
    }
    public void setPayRate(double payRate){
        this.payRate = payRate;
    }

    // Method to calculate gross pay
    public double getGrossPay(){
        return hoursWorked * payRate;
    }
}
