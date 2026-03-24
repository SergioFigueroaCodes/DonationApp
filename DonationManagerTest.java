package donation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

// Sergio Figueroa
// CEN 3024C-23585
// March 23, 2026,
// DonationManagerTest.java
// This class tests the main features of the DonationManager class.
// It checks that donations can be added, removed, updated, totaled by fund,
// and loaded from a file correctly.

public class DonationManagerTest {

    // These objects are used in multiple test methods.
    private DonationManager manager;
    private InputValidator validator;
    private Donation sampleDonation;

    // Sets up fresh test data before each test runs.
    @BeforeEach
    void setUp() {
        manager = new DonationManager();
        validator = new InputValidator();

        sampleDonation = new Donation(
                "111111",
                "John Smith",
                "johnsmith@email.com",
                LocalDate.of(2024, 1, 15),
                150.00,
                "General",
                "cash"
        );
    }

    // Method: test add donation
    // Purpose: checks that a donation is added to the manager correctly.
    @Test
    @DisplayName("Add Donation Test")
    void testAddDonation() {
        manager.addDonation(sampleDonation);

        assertEquals(1, manager.getDonationCount(), "Donation count should be 1 after adding.");
        assertNotNull(manager.findDonationById("111111"), "Donation should be found after adding.");
    }

    // Method: test remove donation
    // Purpose: checks that a donation can be removed from the manager.
    @Test
    @DisplayName("Remove Donation Test")
    void testRemoveDonation() {
        manager.addDonation(sampleDonation);

        boolean removed = manager.removeDonation("111111");

        assertTrue(removed, "Donation should be removed successfully.");
        assertNull(manager.findDonationById("111111"), "Donation should no longer exist after removal.");
        assertEquals(0, manager.getDonationCount(), "Donation count should be 0 after removal.");
    }

    // Method: test update donation
    // Purpose: checks that an existing donation can be updated correctly.

    @Test
    @DisplayName("Update Donation Test")
    void testUpdateDonation() {
        manager.addDonation(sampleDonation);

        boolean updated = manager.updateDonation(
                "111111",
                "Jane Smith",
                "janesmith@email.com",
                LocalDate.of(2024, 2, 20),
                300.00,
                "Missions",
                "card"
        );

        Donation updatedDonation = manager.findDonationById("111111");

        assertTrue(updated, "Donation should be updated successfully.");
        assertNotNull(updatedDonation, "Updated donation should still exist.");
        assertEquals("Jane Smith", updatedDonation.getDonorName(), "Donor name should be updated.");
        assertEquals("janesmith@email.com", updatedDonation.getDonorEmail(), "Donor email should be updated.");
        assertEquals(LocalDate.of(2024, 2, 20), updatedDonation.getDonationDate(), "Donation date should be updated.");
        assertEquals(300.00, updatedDonation.getAmount(), 0.001, "Amount should be updated.");
        assertEquals("Missions", updatedDonation.getFund(), "Fund should be updated.");
        assertEquals("card", updatedDonation.getPaymentMethod(), "Payment method should be updated.");
    }

    // Method: test calculate total by fund
    // Purpose: checks that the total donation amount for a specific fund is calculated correctly.
    @Test
    @DisplayName("Custom Action Total By Fund Test")
    void testCalculateTotalByFund() {
        Donation donation1 = new Donation(
                "111111",
                "John Smith",
                "johnsmith@email.com",
                LocalDate.of(2024, 1, 15),
                150.00,
                "General",
                "cash"
        );

        Donation donation2 = new Donation(
                "222222",
                "Mary Jones",
                "maryjones@email.com",
                LocalDate.of(2024, 2, 10),
                220.50,
                "General",
                "card"
        );

        Donation donation3 = new Donation(
                "333333",
                "David Lee",
                "davidlee@email.com",
                LocalDate.of(2024, 3, 5),
                75.25,
                "Youth",
                "check"
        );

        manager.addDonation(donation1);
        manager.addDonation(donation2);
        manager.addDonation(donation3);

        double total = manager.calculateTotalByFund("General");

        assertEquals(370.50, total, 0.001, "Total for General fund should be correct.");
    }

    // Method: test load from file
    // Purpose: checks that donation records are loaded from a file correctly.
    // Throws: file not found exception if the file cannot be found
    @Test
    @DisplayName("Load File Test")
    void testLoadFromFile() throws FileNotFoundException {
        int loadedCount = manager.loadFromFile("donations", validator);

        assertEquals(20, loadedCount, "The file should load 20 donations.");
        assertEquals(20, manager.getDonationCount(), "Donation manager should contain 20 donations after loading.");
        assertNotNull(manager.findDonationById("000001"), "First donation from file should exist.");
        assertNotNull(manager.findDonationById("000020"), "Last donation from file should exist.");
    }
}