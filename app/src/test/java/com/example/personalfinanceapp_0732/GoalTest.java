package com.example.personalfinanceapp_0732;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class GoalTest {

    @Test
    public void constructor_setsAllFieldsCorrectly() {
        Goal goal = new Goal("New Laptop", 2000.0, 500.0);

        assertEquals("New Laptop", goal.getTitle());
        assertEquals(2000.0, goal.getTargetAmount(), 0.001);
        assertEquals(500.0, goal.getSavedAmount(), 0.001);
    }

    @Test
    public void setSavedAmount_updatesSavedAmount() {
        Goal goal = new Goal("Vacation", 1000.0, 200.0);
        goal.setSavedAmount(400.0);

        assertEquals(400.0, goal.getSavedAmount(), 0.001);
    }

    @Test
    public void setTargetAmount_updatesTargetAmount() {
        Goal goal = new Goal("Vacation", 1000.0, 200.0);
        goal.setTargetAmount(1500.0);

        assertEquals(1500.0, goal.getTargetAmount(), 0.001);
    }

    @Test
    public void setId_updatesId() {
        Goal goal = new Goal("Vacation", 1000.0, 200.0);
        goal.setId(3);

        assertEquals(3, goal.getId());
    }
}