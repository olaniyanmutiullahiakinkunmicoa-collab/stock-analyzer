package com.olaniyan;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StockAnalyzerTest {

    StockAnalyzer analyzer = new StockAnalyzer();

    @Test
    void testCalculateAveragePrice() {

        double[] prices = {10,20,30};

        assertEquals(20.0,
                analyzer.calculateAveragePrice(prices));

    }

    @Test
    void testFindMaximumPrice() {

        double[] prices = {10,25,15};

        assertEquals(25.0,
                analyzer.findMaximumPrice(prices));

    }

    @Test
    void testSinglePriceAverage() {

        double[] prices = {50};

        assertEquals(50.0,
                analyzer.calculateAveragePrice(prices));

    }

}
