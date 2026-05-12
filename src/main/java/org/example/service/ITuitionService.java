package org.example.service;

import org.example.model.TuitionFeePayment;

public interface ITuitionService {

    double calculateFee(int units, double discountRate);

    void makePayment(double paymentAmount);

    double getRemainingBalance();
}
