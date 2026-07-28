package main.service;

import main.domain.Trade;
import main.util.*;
import java.io.IOException;

public class TradeService{

    public void saveTrades(Trade trade) {
        try {
            CsvWriter csvWriter = new CsvWriter();
            csvWriter.appendTrade(trade);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}