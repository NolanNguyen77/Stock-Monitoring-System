package com.myproject;

import java.util.List;
import java.util.stream.Collectors;

public class HoseAdapter implements PriceFetcher {
    private HosePriceFetchLib hoseLib;
    private List<String> stockCodes;
 
    public HoseAdapter(HosePriceFetchLib hoseLib, List<String> stockCodes) 
    {
        this.hoseLib = hoseLib;
        this.stockCodes = stockCodes;

        // TODO: Implement constructor
    }

    @Override
    public List<StockPrice> fetch() 
    {
        List<HoseData> hoseDataList = hoseLib.getPrices(stockCodes);
        return hoseDataList.stream().map(this::convertToStockPrice).collect(Collectors.toList());
        
        // TODO: Fetch stock data and convert it to StockPrice list
    }

    private StockPrice convertToStockPrice( HoseData hoseData )
    {
        return new StockPrice(hoseData.getStockCode(), hoseData.getPrice(), hoseData.getVolume(), hoseData.getTimestamp());
    }
}
