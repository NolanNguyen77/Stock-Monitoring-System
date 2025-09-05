package com.myproject;

import java.util.HashMap;
import java.util.Map;

public class StockRealtimePriceView implements StockViewer {
    private final Map<String, Double> lastPrices = new HashMap<>();

    @Override
    public void onUpdate(StockPrice stockPrice) 
    {
        double newPrice = stockPrice.getAvgPrice();
        String newCode = stockPrice.getCode();

        if( !lastPrices.containsKey(newCode) || ( lastPrices.get(newCode) != newPrice ) ) 
        {
            Logger.logRealtime(newCode, newPrice);
            lastPrices.put( newCode, newPrice );
        }
        // TODO: Implement logic to check if price has changed and log it
    }
}
