package donation;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

// Sergio Figueroa
// CEN 3024C-23585
// March 23, 2026,
// InputValidator.java
// This class validates donation input for the program.
// It checks that entered data follows the required rules.

public class InputValidator {

    // valid fund options
    private final String[] validFunds = {
            "General",
            "Missions",
            "Building",
            "Youth"
    };

    // valid payment method options
    private final String[] validPaymentMethods = {
            "cash",
            "check",
            "card"
    };

    // Method: validate donation id
    // Purpose: checks if donation id is exactly 6 digits
    // Return: true if valid, otherwise false
    public boolean isValidDonationId(String id) {
        return id != null && id.matches("\\d{6}");
    }

    // Method: validate name
    // Purpose: checks if donor name is not blank and contains valid characters
    // Return: true if valid, otherwise false
    public boolean isValidName(String name) {
        return name != null
                && !name.trim().isEmpty()
                && name.matches("[A-Za-z][A-Za-z .'-]*");
    }

    // Method: validate email
    // Purpose: checks if email follows a valid format
    // Return: true if valid, otherwise false
    public boolean isValidEmail(String email) {
        return email != null
                && email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        );
    }

    // Method: validate date
    // Purpose: checks if date is valid, not before 1930, and not in the future
    // Return: true if valid, otherwise false
    public boolean isValidDate(String dateText) {
        try {
            LocalDate date = LocalDate.parse(dateText);
            LocalDate earliestDate = LocalDate.of(1930, 1, 1);

            return !date.isBefore(earliestDate)
                    && !date.isAfter(LocalDate.now());

        } catch (DateTimeParseException e) {
            return false;
        }
    }

    // Method: parse date
    // Purpose: converts text into a LocalDate value
    // Return: parsed date
    public LocalDate parseDate(String dateText) {
        return LocalDate.parse(dateText);
    }

    // Method: validate amount
    // Purpose: checks if amount is within allowed range
    // Return: true if valid, otherwise false
    public boolean isValidAmount(String amountText) {
        try {
            double amount = Double.parseDouble(amountText);

            return amount >= 0.00 && amount <= 100000.00;

        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Method: parse amount
    // Purpose: converts text into a double value
    // Return: parsed amount
    public double parseAmount(String amountText) {
        return Double.parseDouble(amountText);
    }

    // Method: validate fund
    // Purpose: checks if fund matches one of the allowed options
    // Return: true if valid, otherwise false
    public boolean isValidFund(String fund) {
        for (String validFund : validFunds) {
            if (validFund.equalsIgnoreCase(fund)) {
                return true;
            }
        }

        return false;
    }

    // Method: normalize fund
    // Purpose: returns the fund name in the correct format
    // Return: formatted fund name
    public String normalizeFund(String fund) {
        for (String validFund : validFunds) {
            if (validFund.equalsIgnoreCase(fund)) {
                return validFund;
            }
        }

        return fund;
    }

    // Method: validate payment method
    // Purpose: checks if payment method matches an allowed option
    // Return: true if valid, otherwise false
    public boolean isValidPaymentMethod(String paymentMethod) {
        for (String validMethod : validPaymentMethods) {
            if (validMethod.equalsIgnoreCase(paymentMethod)) {
                return true;
            }
        }

        return false;
    }

    // Method: normalize payment method
    // Purpose: returns payment method in lowercase format
    // Return: formatted payment method
    public String normalizePaymentMethod(String paymentMethod) {
        return paymentMethod.toLowerCase();
    }
}