package com.myproject;

import java.util.HashMap;
import java.util.Map;

public class StockAlertView implements StockViewer {
    private double alertThresholdHigh;
    private double alertThresholdLow;
    private Map<String, Double> lastAlertedPrices = new HashMap<>(); // TODO: Stores last alerted price per stock

    public StockAlertView(double highThreshold, double lowThreshold) 
    {
        this.alertThresholdHigh = highThreshold;
        this.alertThresholdLow = lowThreshold;
        // TODO: Implement constructor
    }

    @Override
    public void onUpdate(StockPrice stockPrice) 
    {
        double price = stockPrice.getAvgPrice();
        String stockCode = stockPrice.getCode();

        if (price >= alertThresholdHigh && (!lastAlertedPrices.containsKey(stockCode) || lastAlertedPrices.get(stockCode) < alertThresholdHigh)) {
            alertAbove(stockCode, price);
            lastAlertedPrices.put(stockCode, price);
        }
        if (price <= alertThresholdLow && (!lastAlertedPrices.containsKey(stockCode) || lastAlertedPrices.get(stockCode) > alertThresholdLow)) {
            alertBelow(stockCode, price);
            lastAlertedPrices.put(stockCode, price);
        }
        // TODO: Implement alert logic based on threshold conditions
    }

    private void alertAbove(String stockCode, double price) 
    {
        Logger.logAlert(stockCode, price);
        // TODO: Call Logger to log the alert
        Logger.notImplementedYet("alertAbove");
    }

    private void alertBelow(String stockCode, double price) 
    {
        Logger.logAlert(stockCode, price);
        // TODO: Call Logger to log the alert
        Logger.notImplementedYet("alertBelow");
    }
}
