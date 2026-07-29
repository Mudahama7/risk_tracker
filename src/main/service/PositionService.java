package main.service;

import java.util.*;
import java.util.stream.Collectors;
import main.domain.Position;
import main.domain.Trade;

public class PositionService {

    public List<Position> loadPositions(List<Trade> trades)
    {
        return trades.stream()
                .collect(Collectors.groupingBy(
                        Trade::symbol,
                        Collectors.collectingAndThen(
                                Collectors.reducing(
                                        PositionAccumulator.ZERO,
                                        PositionAccumulator::fromTrade,
                                        PositionAccumulator::combine),
                                PositionAccumulator::toPosition
                        )
                ))
                .values()
                .stream()
                .toList();
    }

    private record PositionAccumulator(
            String symbol,
            String sector,
            int totalQuantity,
            double totalBuyCost,
            int totalBuyQuantity
    )
    {
        static final PositionAccumulator ZERO = new PositionAccumulator(null, null, 0, 0.0, 0);

        static PositionAccumulator fromTrade(Trade trade) {
            boolean isBuy = "BUY".equalsIgnoreCase(trade.type());
            int buyQty = isBuy ? trade.quantity() : 0;
            double buyCost = isBuy ? trade.quantity() * trade.price() : 0.0;
            int netQty = isBuy ? trade.quantity() : -trade.quantity();

            return new PositionAccumulator(trade.symbol(), trade.sector(), netQty, buyCost, buyQty);
        }

        static PositionAccumulator combine(PositionAccumulator a, PositionAccumulator b) {
            if (a.symbol == null) return b;
            if (b.symbol == null) return a;

            return new PositionAccumulator(
                    a.symbol,
                    a.sector != null ? a.sector : b.sector,
                    a.totalQuantity + b.totalQuantity,
                    a.totalBuyCost + b.totalBuyCost,
                    a.totalBuyQuantity + b.totalBuyQuantity
            );
        }

        Position toPosition() {
            double averageCost = (totalBuyQuantity > 0) ? (totalBuyCost / totalBuyQuantity) : 0.0;
            return new Position(symbol, sector, totalQuantity, averageCost);
        }
    }

    public Map<String, Double> calculateSectorExposure(
            List<Position> positions,
            Map<String, Double> currentPrices
    )
    {
        return positions.stream()
                .filter(position -> position.totalQuantity() > 0)
                .collect(Collectors.groupingBy(
                        position -> position.sector() != null ? position.sector() : "UNKNOWN",
                        Collectors.summingDouble(position -> {
                            double price = currentPrices.getOrDefault(
                                    position.symbol(),
                                    position.averageCost()
                            );
                            return position.totalQuantity() * price;
                        })
                ));
    }

    public RiskMetrics calculateRiskMetrics(
            List<Position> positions,
            Map<String, Double> currentPrices
    ) {
        List<Position> activePositions = positions.stream()
                .filter(p -> p.totalQuantity() > 0)
                .toList();

        if (activePositions.isEmpty()) {
            return new RiskMetrics(0.0, 0.0, 0.0);
        }

        double totalCostBasis = 0.0;
        double totalCurrentValue = 0.0;

        for (Position pos : activePositions) {
            double price = currentPrices.getOrDefault(pos.symbol(), pos.averageCost());

            totalCostBasis += pos.totalQuantity() * pos.averageCost();
            totalCurrentValue += pos.totalQuantity() * price;
        }

        double peak = Math.max(totalCostBasis, totalCurrentValue);
        double trough = Math.min(totalCostBasis, totalCurrentValue);

        // Drawdown = (Peak - Trough) / Peak
        double maxDrawdown = (peak > 0) ? ((peak - trough) / peak) * 100.0 : 0.0;

        return new RiskMetrics(peak, trough, maxDrawdown);
    }
}