package models;

public class Customer {

    private final int customerId;
    private final String name;
    private final double salary;
    private final int creditScore;

    public Customer(int customerId, String name, double salary, int creditScore) {
        this.customerId = customerId;
        this.name = name;
        this.salary = salary;
        this.creditScore = creditScore;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public int getCreditScore() {
        return creditScore;
    }
}