package org.example.service;

public class TuitionFeePayment {

    private final double PRICE_PER_UNIT = 1000.00;
    private double balance;
    private double totalTuition;


    public double calculateTuitionFee(int units, double discountRate) {

        totalTuition = units * PRICE_PER_UNIT;

        if (discountRate != 0) {
            totalTuition = totalTuition - (totalTuition * discountRate);


        }

        balance = totalTuition;

        return totalTuition;


    }

    public void makePayment(double paymentAmount) {

        balance = balance - paymentAmount;

        if(balance < 0) {
        balance = 0;

    }
}

    public double getRemainingBalance() {

        return balance;


    }

    @Override
    public String toString() {
        return "Total Tuition Fee: " + totalTuition +
                "\nRemaining Balance: " + balance;

    }
}


