package donation;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

// Your Name
// Course Name
// March 23, 2026,
// DonationManager.java
// This class manages donation records for the donation tracking program.
// It handles adding, finding, updating, removing, displaying, and loading
// donation data so the main application can focus on user interaction.

public class DonationManager {

    // Stores all donation records currently in memory.
    private final ArrayList<Donation> donations;


    // Creates an empty list that will store donation objects.
    public DonationManager() {
        donations = new ArrayList<>();
    }

    // Method add donation
    // Purpose is to add a new donation object to the donation list.
    public void addDonation(Donation donation) {
        donations.add(donation);
    }

    // Method find donation by ID
    // Purpose is to Search the donation list for a donation with a matching ID.
    // Parameters: donation ID - the ID being searched for
    // Return: the matching Donation object if found, otherwise null
    public Donation findDonationById(String donationId) {
        for (Donation donation : donations) {
            if (donation.getDonationId().equals(donationId)) {
                return donation;
            }
        }
        return null;
    }


    // Purpose is to check whether a donation ID is already in use.
    // Parameters: donation ID - the ID to check
    // Return: true if the ID exists, otherwise false
    public boolean idExists(String donationId) {
        return findDonationById(donationId) != null;
    }

    // Method: remove Donation
    // Purpose is to remove a donation from the list using its donation ID.
    // Parameters: donation ID - the ID of the donation to remove
    // Return: true if the donation was removed, otherwise false
    public boolean removeDonation(String donationId) {
        Donation donation = findDonationById(donationId);

        if (donation != null) {
            donations.remove(donation);
            return true;
        }

        return false;
    }

    // Method: get donation count
    // Purpose: Returns the total number of donations currently stored.
    // Return: the number of donations in the list
    public int getDonationCount() {
        return donations.size();
    }


    // Purpose is to update the details of an existing donation based on its ID.
    // Parameters:donation ID - the ID of the donation to update
    // donorName - the updated donor name
    // donorEmail - the updated donor email
    // donationDate - the updated donation date
    // amount - the updated donation amount
    // fund - the updated donation fund
    // paymentMethod - the updated payment method
    // Return: true if the donation was found and updated, otherwise false
    public boolean updateDonation(
            String donationId,
            String donorName,
            String donorEmail,
            LocalDate donationDate,
            double amount,
            String fund,
            String paymentMethod
    ) {
        Donation donation = findDonationById(donationId);

        if (donation == null) {
            return false;
        }

        donation.setDonorName(donorName);
        donation.setDonorEmail(donorEmail);
        donation.setDonationDate(donationDate);
        donation.setAmount(amount);
        donation.setFund(fund);
        donation.setPaymentMethod(paymentMethod);

        return true;
    }

    // Method: display all donations
    // Purpose: displays all donation records to the console.
    public void displayAllDonations() {
        if (donations.isEmpty()) {
            System.out.println("No donation records found.");
            return;
        }

        for (Donation donation : donations) {
            System.out.println(donation);
        }
    }

    // Method: calculate total by fund
    // Purpose: calculates the total donation amount for a specific fund.
    // Parameters: fund the fund name to total
    // Return: the total amount donated to that fund
    public double calculateTotalByFund(String fund) {
        double total = 0.0;

        for (Donation donation : donations) {
            if (donation.getFund().equalsIgnoreCase(fund)) {
                total += donation.getAmount();
            }
        }

        return total;
    }

    // Method: load from file
    // Purpose is to Read donation records from a file, validates them,
    // and adds valid donations to the list.
    // Parameters:file path the path to the input file
    // validator - the input validator object used to validate file data
    // Return: the number of successfully loaded donation records
    // Throws: file not found exception if the file cannot be opened
    public int loadFromFile(String filePath, InputValidator validator) throws FileNotFoundException {
        Scanner fileScanner = new Scanner(new File(filePath));
        int loadedCount = 0;

        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine().trim();

            if (line.isEmpty()) {
                continue;
            }

            String[] parts = line.split(",");

            if (parts.length != 7) {
                continue;
            }

            if (createDonationFromFileParts(parts, validator)) {
                loadedCount++;
            }
        }

        fileScanner.close();
        return loadedCount;
    }

    // Method: create donation from file parts
    // Purpose is to Validate one donation record read from the file and,
    // if valid, creates and adds a Donation object to the list.
    // Parameters:parts of the array of values read from one line of the file
    // validator - the input validator object used to validate and parse input
    // Return: true if the donation was successfully created and added, otherwise false
    private boolean createDonationFromFileParts(String[] parts, InputValidator validator) {
        String donationId = parts[0].trim();
        String donorName = parts[1].trim();
        String donorEmail = parts[2].trim();
        String donationDateText = parts[3].trim();
        String amountText = parts[4].trim();
        String fund = parts[5].trim();
        String paymentMethod = parts[6].trim();

        if (!validator.isValidDonationId(donationId)) {
            return false;
        }

        if (idExists(donationId)) {
            return false;
        }

        if (!validator.isValidName(donorName)) {
            return false;
        }

        if (!validator.isValidEmail(donorEmail)) {
            return false;
        }

        if (!validator.isValidDate(donationDateText)) {
            return false;
        }

        if (!validator.isValidAmount(amountText)) {
            return false;
        }

        if (!validator.isValidFund(fund)) {
            return false;
        }

        if (!validator.isValidPaymentMethod(paymentMethod)) {
            return false;
        }

        Donation donation = new Donation(
                donationId,
                donorName,
                donorEmail,
                validator.parseDate(donationDateText),
                validator.parseAmount(amountText),
                validator.normalizeFund(fund),
                validator.normalizePaymentMethod(paymentMethod)
        );

        addDonation(donation);
        return true;
    }
}