package main.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import main.domain.Trade;

public class CsvReader {

    public List<Trade> readTrades() throws IOException {
        Path path = Path.of("src/resources/trades.csv");
        return Files.lines(path)
                .skip(1)
                .filter(line -> !line.isBlank())
                .map(line -> line.split(","))
                .map(tokens -> new Trade(
                        tokens[0].trim(),
                        tokens[1].trim(),
                        tokens[2].trim(),
                        Integer.parseInt(tokens[3].trim()),
                        Double.parseDouble(tokens[4].trim()),
                        tokens[5].trim()
                ))
                .collect(Collectors.toList());
    }

    public Map<String, Double> readMarketPrices() throws IOException {
        Path path = Path.of("src/resources/market_prices.csv");
        return Files.lines(path)
                .skip(1)
                .filter(line -> !line.isBlank())
                .map(line -> line.split(","))
                .collect(Collectors.toMap(
                        tokens -> tokens[0].trim(),
                        tokens -> Double.parseDouble(tokens[1].trim())
                ));
    }

}