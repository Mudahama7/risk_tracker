package main.service;

import main.domain.*;
import java.util.*;
import java.util.stream.Collectors;

public class ProfitAndLossService{


    public ProfitAndLoss calculateProfitAndLoss(
            List<Position> positions,
            Map<String, Double> currentPrices,
            List<Trade> trades
    ) {

        Map<String, Double> averageCostMap = positions.stream()
                .collect(Collectors.toMap(
                        Position::symbol,
                        Position::averageCost,
                        (cost1, cost2) -> cost1
                ));

        double plRealized = trades.stream()
                .filter(trade -> "SELL".equalsIgnoreCase(trade.type()))
                .mapToDouble(trade -> {
                    double avgCost = averageCostMap.getOrDefault(trade.symbol(), 0.0);
                    return (trade.price() - avgCost) * trade.quantity();
                })
                .sum();

        double plUnrealized = positions.stream()
                .filter(position -> position.totalQuantity() > 0)
                .mapToDouble(position -> {
                    double currentPrice = currentPrices.getOrDefault(position.symbol(), position.averageCost());
                    return (currentPrice - position.averageCost()) * position.totalQuantity();
                })
                .sum();

        return new ProfitAndLoss(plRealized, plUnrealized);
    }

}