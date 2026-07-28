package main.domain;

public record Portfolio(
        String symbol,
        String sector,
        int totalQuantity,
        double marketPrice
){}