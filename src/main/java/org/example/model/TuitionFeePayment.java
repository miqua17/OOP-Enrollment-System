package org.example.model;

public class TuitionFeePayment {

    private int studentID;
    private double totalTuition;
    private double balance;

    public TuitionFeePayment() {}

    public TuitionFeePayment(int studentID) {
        this.studentID = studentID;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public double getTotalTuition() {
        return totalTuition;
    }

    public void setTotalTuition(double totalTuition) {
        this.totalTuition = totalTuition;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "TuitionFeePayment{" +
                "studentID=" + studentID +
                ", totalTuition=" + totalTuition +
                ", balance=" + balance +
                '}';
    }
}
