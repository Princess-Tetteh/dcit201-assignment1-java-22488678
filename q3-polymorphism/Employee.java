/*
 * Name: Princess Akua Tetteh
 * Student ID: 22488678
 * Question: 3 - Polymorphism
 */

public class Employee {

    private String name;
    private String staffId;
    protected double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried Employee";
    }

    @Override
    public String toString() {
        return "Name: " + name
            + " | Staff ID: " + staffId
            + " | Role: " + getRole()
            + " | Monthly Pay: GHS "
            + String.format("%.2f", calculatePay());
    }
}