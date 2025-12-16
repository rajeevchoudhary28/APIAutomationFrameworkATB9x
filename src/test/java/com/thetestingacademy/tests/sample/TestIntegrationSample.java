package com.thetestingacademy.tests.sample;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestIntegrationSample {

    // create a booking, create a token
    // get booking
    // update the booking
    // delete the booking

    @Test(groups = "qa", priority = 1)
    @Owner("Parmod")
    @Description("TC#INT1 - Step 1. Verify that the booking can be created")
    public void testCreateBookingId(){
        Assert.assertTrue(true);
    }

    @Test(groups = "qa", priority = 2)
    @Owner("Parmod")
    @Description("TC#INT1 - Step 2. Verify that the booking by id")
    public void testVerifyBookingId(){
        Assert.assertTrue(true);
    }

    @Test(groups = "qa", priority = 3)
    @Owner("Parmod")
    @Description("TC#INT1 - Step 3. Verify Update booking by ID")
    public void testUpdateBookingByID(){
        Assert.assertTrue(true);
    }

    @Test(groups = "qa", priority = 4)
    @Owner("Parmod")
    @Description("TC#INT1 - Step 4. Delete the booking by ID")
    public void testDeleteBookingByID(){
        Assert.assertTrue(true);
    }

}
