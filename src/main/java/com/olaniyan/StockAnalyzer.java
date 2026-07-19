package com.olaniyan;

public class StockAnalyzer {

    public double calculateAveragePrice(double[] prices) {

        double sum = 0;

        for (double price : prices) {
            sum += price;
        }

        return sum / prices.length;
    }

    public double findMaximumPrice(double[] prices) {

        double max = prices[0];

        for (double price : prices) {

            if (price > max) {
                max = price;
            }

        }

        return max;
    }

}
