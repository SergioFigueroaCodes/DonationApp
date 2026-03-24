package donation;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.Scanner;

// Sergio Figueroa
// CEN 3024C-23585
// March 23, 2026,
// DonationApp.java
// This class runs the donation management system.
// It handles the menu and user interaction.

public class DonationApp {

    // used for user input
    private final Scanner scanner;

    // manages donation data
    private final DonationManager manager;

    // validates user input
    private final InputValidator validator;

    // creates main objects used in the program
    public DonationApp() {
        scanner = new Scanner(System.in);
        manager = new DonationManager();
        validator = new InputValidator();
    }

    // Method: main
    // Purpose: starts the program
    public static void main(String[] args) {
        DonationApp app = new DonationApp();
        app.run();
    }

    // Method: run program
    // Purpose: controls menu loop and user choices
    public void run() {
        boolean running = true;

        while (running) {
            displayMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    loadDonationDataFromFile();
                    break;
                case "2":
                    manager.displayAllDonations();
                    break;
                case "3":
                    createDonation();
                    break;
                case "4":
                    removeDonation();
                    break;
                case "5":
                    updateDonation();
                    break;
                case "6":
                    showTotalDonationsByFund();
                    break;
                case "7":
                    running = false;
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid menu option. Please enter a number from 1 to 7.");
            }

            System.out.println();
        }

        scanner.close();
    }

    // Method: display menu
    // Purpose: shows menu options to the user
    private void displayMenu() {
        System.out.println("Donation Management System");
        System.out.println("1. Load donation data from file");
        System.out.println("2. Display all donation data");
        System.out.println("3. Create donation");
        System.out.println("4. Remove donation");
        System.out.println("5. Update donation");
        System.out.println("6. Show total donations by fund");
        System.out.println("7. Exit");
        System.out.print("Choose an option: ");
    }

    // Method: load donation data from file
    // Purpose: loads donation records from a file
    private void loadDonationDataFromFile() {
        String filePath;

        while (true) {
            System.out.print("Enter file path: ");
            filePath = scanner.nextLine().trim();

            if (filePath.isEmpty()) {
                System.out.println("File path cannot be blank.");
                continue;
            }

            try {
                int loadedCount = manager.loadFromFile(filePath, validator);
                System.out.println(loadedCount + " donation(s) loaded successfully.");
                break;
            } catch (FileNotFoundException e) {
                System.out.println("File not found.");
                break;
            }
        }
    }

    // Method: create donation
    // Purpose: collects input and creates a new donation
    private void createDonation() {

        String donationId;
        String donorName;
        String donorEmail;
        String donationDateText;
        String amountText;
        String fund;
        String paymentMethod;

        // get valid donation id
        while (true) {
            System.out.print("Enter donation ID (6 digits): ");
            donationId = scanner.nextLine().trim();

            if (!validator.isValidDonationId(donationId)) {
                System.out.println("Donation ID must be exactly 6 digits.");
                continue;
            }

            if (manager.idExists(donationId)) {
                System.out.println("A donation with that ID already exists.");
                continue;
            }

            break;
        }

        // get valid name
        while (true) {
            System.out.print("Enter donor name: ");
            donorName = scanner.nextLine().trim();

            if (!validator.isValidName(donorName)) {
                System.out.println("Invalid donor name.");
                continue;
            }

            break;
        }

        // get valid email
        while (true) {
            System.out.print("Enter donor email: ");
            donorEmail = scanner.nextLine().trim();

            if (!validator.isValidEmail(donorEmail)) {
                System.out.println("Invalid email format.");
                continue;
            }

            break;
        }

        // get valid date
        while (true) {
            System.out.print("Enter donation date (YYYY-MM-DD): ");
            donationDateText = scanner.nextLine().trim();

            if (!validator.isValidDate(donationDateText)) {
                System.out.println("Invalid date.");
                continue;
            }

            break;
        }

        // get valid amount
        while (true) {
            System.out.print("Enter donation amount: ");
            amountText = scanner.nextLine().trim();

            if (!validator.isValidAmount(amountText)) {
                System.out.println("Invalid amount.");
                continue;
            }

            break;
        }

        // get valid fund
        while (true) {
            System.out.print("Enter fund (General, Missions, Building, Youth): ");
            fund = scanner.nextLine().trim();

            if (!validator.isValidFund(fund)) {
                System.out.println("Invalid fund.");
                continue;
            }

            fund = validator.normalizeFund(fund);
            break;
        }

        // get valid payment method
        while (true) {
            System.out.print("Enter payment method (cash, check, card): ");
            paymentMethod = scanner.nextLine().trim();

            if (!validator.isValidPaymentMethod(paymentMethod)) {
                System.out.println("Invalid payment method.");
                continue;
            }

            paymentMethod = validator.normalizePaymentMethod(paymentMethod);
            break;
        }

        Donation donation = new Donation(
                donationId,
                donorName,
                donorEmail,
                validator.parseDate(donationDateText),
                validator.parseAmount(amountText),
                fund,
                paymentMethod
        );

        manager.addDonation(donation);

        System.out.println("Donation created successfully.");
        System.out.println(donation);
    }

    // Method: remove donation
    // Purpose: removes a donation using id
    private void removeDonation() {
        System.out.print("Enter donation ID to remove: ");
        String donationId = scanner.nextLine().trim();

        if (!validator.isValidDonationId(donationId)) {
            System.out.println("Donation ID must be exactly 6 digits.");
            return;
        }

        boolean removed = manager.removeDonation(donationId);

        if (removed) {
            System.out.println("Donation removed successfully.");
        } else {
            System.out.println("Donation not found.");
        }
    }

    // Method: update donation
    // Purpose: updates an existing donation
    private void updateDonation() {

        System.out.print("Enter donation ID to update: ");
        String donationId = scanner.nextLine().trim();

        if (!validator.isValidDonationId(donationId)) {
            System.out.println("Donation ID must be exactly 6 digits.");
            return;
        }

        Donation existingDonation = manager.findDonationById(donationId);

        if (existingDonation == null) {
            System.out.println("Donation not found.");
            return;
        }

        String donorName;
        String donorEmail;
        String donationDateText;
        String amountText;
        String fund;
        String paymentMethod;

        // repeat same validation steps
        while (true) {
            System.out.print("Enter new donor name: ");
            donorName = scanner.nextLine().trim();

            if (!validator.isValidName(donorName)) {
                System.out.println("Invalid donor name.");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Enter new donor email: ");
            donorEmail = scanner.nextLine().trim();

            if (!validator.isValidEmail(donorEmail)) {
                System.out.println("Invalid email.");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Enter new donation date: ");
            donationDateText = scanner.nextLine().trim();

            if (!validator.isValidDate(donationDateText)) {
                System.out.println("Invalid date.");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Enter new amount: ");
            amountText = scanner.nextLine().trim();

            if (!validator.isValidAmount(amountText)) {
                System.out.println("Invalid amount.");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Enter new fund: ");
            fund = scanner.nextLine().trim();

            if (!validator.isValidFund(fund)) {
                System.out.println("Invalid fund.");
                continue;
            }

            fund = validator.normalizeFund(fund);
            break;
        }

        while (true) {
            System.out.print("Enter new payment method: ");
            paymentMethod = scanner.nextLine().trim();

            if (!validator.isValidPaymentMethod(paymentMethod)) {
                System.out.println("Invalid payment method.");
                continue;
            }

            paymentMethod = validator.normalizePaymentMethod(paymentMethod);
            break;
        }

        boolean updated = manager.updateDonation(
                donationId,
                donorName,
                donorEmail,
                validator.parseDate(donationDateText),
                validator.parseAmount(amountText),
                fund,
                paymentMethod
        );

        if (updated) {
            System.out.println("Donation updated successfully.");
            System.out.println(manager.findDonationById(donationId));
        } else {
            System.out.println("Donation update failed.");
        }
    }

    // Method: show total donations by fund
    // Purpose: shows total amount for a selected fund
    private void showTotalDonationsByFund() {
        String fund;

        while (true) {
            System.out.print("Enter fund: ");
            fund = scanner.nextLine().trim();

            if (!validator.isValidFund(fund)) {
                System.out.println("Invalid fund.");
                continue;
            }

            fund = validator.normalizeFund(fund);
            break;
        }

        double total = manager.calculateTotalByFund(fund);

        System.out.println("Total donations for " + fund + ": $" + String.format("%.2f", total));
    }
}