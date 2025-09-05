package com.myproject;

import java.util.*;

public class StockFeeder 
{
    private List<Stock> stockList = new ArrayList<>();
    private Map<String, List<StockViewer>> viewers = new HashMap<>();
    private static StockFeeder instance = null;

    // TODO: Implement Singleton pattern
    private StockFeeder() {}

    public static StockFeeder getInstance() 
    {
        if( instance == null )
        {
            instance = new StockFeeder();
        }
        return instance;
        // TODO: Implement Singleton logic
    }

    public void addStock(Stock stock) 
    {
        if( !stockList.contains(stock) )
        {
            stockList.add(stock);
            viewers.put( stock.getCode(), new ArrayList<>() );
        }
        // TODO: Implement adding a stock to stockList
    }

    public void registerViewer(String code, StockViewer stockViewer) 
    {
        if( !viewers.containsKey(code) )
        {
            Logger.errorRegister(code);
            return;
        }
        viewers.get(code).add(stockViewer);
        // TODO: Implement registration logic, including checking stock existence
    }    

    public void unregisterViewer(String code, StockViewer stockViewer) 
    {
        if( !viewers.containsKey(code) || !viewers.get(code).contains(stockViewer) )
        {
            Logger.errorUnregister(code );
            return;
        }
        viewers.get(code).remove(stockViewer);
        // TODO: Implement unregister logic, including error logging
    }

    public void notify(StockPrice stockPrice) 
    {
        String code = stockPrice.getCode();
        if( viewers.containsKey(code) )
        {  
            for( StockViewer viewer : viewers.get(code) )
            {
                viewer.onUpdate(stockPrice);
            }
        }
        // TODO: Implement notifying registered viewers about price updates
    }
}
