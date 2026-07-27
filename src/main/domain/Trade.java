package risk_tracker.src.main.domain;

public record Trade(
        String id,
        String symbol,
        String sector,
        int quantity,
        double price,
        String type
) {}