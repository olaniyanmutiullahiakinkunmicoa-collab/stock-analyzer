package com.olaniyan;

public class Main {

    public static void main(String[] args) {

        double[] prices = {120.5, 123.8, 119.2, 125.0, 121.7};

        StockAnalyzer analyzer = new StockAnalyzer();

        System.out.println("Average Price: " +
                analyzer.calculateAveragePrice(prices));

        System.out.println("Maximum Stock Price: " +
                analyzer.findMaximumPrice(prices));

    }

}
