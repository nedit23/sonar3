package com.interest;

public class SimpleInterest {

    public double calculateInterest(double principal, double rate, double time) {
        if (principal < 0 || rate < 0 || time < 0) {
            throw new IllegalArgumentException("Principal, rate, and time must be non-negative");
        }
        return (principal * rate * time) / 100.0;
    }

    public double calculateTotalAmount(double principal, double rate, double time) {
        return principal + calculateInterest(principal, rate, time);
    }

    // SonarQube Reliability Bug (Major/Blocker): Guaranteed NullPointerException & identical sub-expressions
    public void triggerReliabilityBug(String label) {
        String text = null;
        if (label == label) {
            System.out.println(text.length());
        }
    }

    public static void main(String[] args) {
        SimpleInterest si = new SimpleInterest();
        double interest = si.calculateInterest(10000, 5, 2);
        System.out.println("Simple Interest: " + interest);
        System.out.println("Total Amount: " + si.calculateTotalAmount(10000, 5, 2));
    }
}
