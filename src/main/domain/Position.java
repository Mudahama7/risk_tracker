package main.domain;

public record Position(
        String symbol,
        String sector,
        int totalQuantity,
        double averageCost
) {}