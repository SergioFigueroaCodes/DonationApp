package donation;

import java.time.LocalDate;

// Sergio Figueroa
// CEN 3024C-23585
// March 23, 2026,
// Donation.java
// This class stores the information for one donation.
// It keeps all donation details together in one object.

public class Donation {

    // donation id number
    private String donationId;

    // donor full name
    private String donorName;

    // donor email address
    private String donorEmail;

    // date of donation
    private LocalDate donationDate;

    // donation amount
    private double amount;

    // fund category
    private String fund;

    // payment method used
    private String paymentMethod;

    // creates a donation object with all required information
    public Donation(
            String donationId,
            String donorName,
            String donorEmail,
            LocalDate donationDate,
            double amount,
            String fund,
            String paymentMethod
    ) {
        this.donationId = donationId;
        this.donorName = donorName;
        this.donorEmail = donorEmail;
        this.donationDate = donationDate;
        this.amount = amount;
        this.fund = fund;
        this.paymentMethod = paymentMethod;
    }

    public String getDonationId() {
        return donationId;
    }

    public void setDonationId(String donationId) {
        this.donationId = donationId;
    }

    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public String getDonorEmail() {
        return donorEmail;
    }

    public void setDonorEmail(String donorEmail) {
        this.donorEmail = donorEmail;
    }

    public LocalDate getDonationDate() {
        return donationDate;
    }

    public void setDonationDate(LocalDate donationDate) {
        this.donationDate = donationDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getFund() {
        return fund;
    }

    public void setFund(String fund) {
        this.fund = fund;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    // Method: convert donation to string
    // Purpose: returns donation details in a readable format
    // Return: formatted donation information
    @Override
    public String toString() {
        return "Donation ID: " + donationId
                + "\nDonor Name: " + donorName
                + "\nDonor Email: " + donorEmail
                + "\nDonation Date: " + donationDate
                + "\nAmount: $" + String.format("%.2f", amount)
                + "\nFund: " + fund
                + "\nPayment Method: " + paymentMethod
                + "\n----------------------------------";
    }
}