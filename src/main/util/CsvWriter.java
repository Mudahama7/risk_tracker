package main.util;

import main.domain.Trade;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Locale;

public class CsvWriter {

    public void appendTrade(Trade trade) throws IOException {
        Path path = Path.of("src/resources/trades.csv");
        boolean fileExists = Files.exists(path);

        if (fileExists && Files.size(path) > 0) {
            ensureLastLineHasNewline(path);
        }

        try (BufferedWriter writer = Files.newBufferedWriter(
                path,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {

            if (!fileExists || Files.size(path) == 0) {
                writer.write("id,symbol,sector,quantity,price,type");
                writer.newLine();
            }

            writer.write(formatTradeToCsv(trade));
            writer.newLine();
        }
    }

    private String formatTradeToCsv(Trade trade) {
        return String.format(Locale.US, "%s,%s,%s,%d,%.2f,%s",
                trade.id(),
                trade.symbol(),
                trade.sector(),
                trade.quantity(),
                trade.price(),
                trade.type()
        );
    }
    
    private void ensureLastLineHasNewline(Path path) throws IOException {
        byte[] bytes = Files.readAllBytes(path);
        if (bytes.length > 0) {
            byte lastByte = bytes[bytes.length - 1];
            if (lastByte != '\n' && lastByte != '\r') {
                try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8, StandardOpenOption.APPEND)) {
                    writer.newLine();
                }
            }
        }
    }

}