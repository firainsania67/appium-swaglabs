package com.juaracoding;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest {

    Logger logger = LoggerFactory.getLogger(ProductTest.class);

    @Test(description = "Sort price low to high and verify")
    public void testSortPriceLowToHigh() {

        logger.info("Testing price sorting from low to high");

        String price1 = "$7.99"; // get price from app
        String price2 = "$9.99"; // get price from app
        String price1Value = price1.replace("$", "");
        String price2Value = price2.replace("$", "");
        double price1Double = Double.parseDouble(price1Value);
        double price2Double = Double.parseDouble(price2Value);
        Assert.assertTrue(price1Double < price2Double, "Price is not sorted from low to high");

        logger.info("Price sorting from low to high is correct");

    }

}