package main.service;

import main.domain.Trade;
import main.util.*;
import java.io.IOException;
import java.util.List;

public class TradeService{

    public void saveTrades(Trade trade) {
        try {
            CsvWriter csvWriter = new CsvWriter();
            csvWriter.appendTrade(trade);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Trade> loadTrades() {
        try {
            CsvReader csvReader = new CsvReader();
            return csvReader.readTrades();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

}