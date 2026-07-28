package main.domain;

public record RiskMetrics(
   Double peak,
   Double trough,
   Double maxDrawdown
) {}