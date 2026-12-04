package com.example.personalfinanceapp_0732;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class BudgetTest {

    @Test
    public void constructor_setsCategoryAndAmount() {
        Budget budget = new Budget("Food", 500.0);

        assertEquals("Food", budget.getCategory());
        assertEquals(500.0, budget.getAmount(), 0.001);
    }

    @Test
    public void setId_updatesId() {
        Budget budget = new Budget("Transport", 200.0);
        budget.setId(5);

        assertEquals(5, budget.getId());
    }

    @Test
    public void setCategory_updatesCategory() {
        Budget budget = new Budget("Bills", 300.0);
        budget.setCategory("Utilities");

        assertEquals("Utilities", budget.getCategory());
    }

    @Test
    public void setAmount_updatesAmount() {
        Budget budget = new Budget("Bills", 300.0);
        budget.setAmount(450.0);

        assertEquals(450.0, budget.getAmount(), 0.001);
    }
}