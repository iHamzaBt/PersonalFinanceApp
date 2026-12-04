package com.example.personalfinanceapp_0732;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class TransactionTest {

    @Test
    public void constructor_setsAllFieldsCorrectly() {
        Transaction transaction = new Transaction(
                "Groceries", "Weekly shopping", 150.0, "expense", "Food");

        assertEquals("Groceries", transaction.getTitle());
        assertEquals("Weekly shopping", transaction.getDescription());
        assertEquals(150.0, transaction.getAmount(), 0.001);
        assertEquals("expense", transaction.getType());
        assertEquals("Food", transaction.getCategory());
    }

    @Test
    public void constructor_setsTimestampAutomatically() {
        Transaction transaction = new Transaction(
                "Salary", "Monthly salary", 3000.0, "income", "Work");

        assertTrue(transaction.getTimestamp() > 0);
    }

    @Test
    public void setAmount_updatesAmount() {
        Transaction transaction = new Transaction(
                "Gift", "Birthday gift", 50.0, "expense", "Personal");
        transaction.setAmount(75.0);

        assertEquals(75.0, transaction.getAmount(), 0.001);
    }

    @Test
    public void setTitle_updatesTitle() {
        Transaction transaction = new Transaction(
                "Gift", "Birthday gift", 50.0, "expense", "Personal");
        transaction.setTitle("Present");

        assertEquals("Present", transaction.getTitle());
    }
}