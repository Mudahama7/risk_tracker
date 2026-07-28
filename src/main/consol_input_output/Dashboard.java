package main.consol_input_output;

import main.domain.*;
import java.util.List;
import java.util.Map;

public class Dashboard{

    public static void printCurrentSituation(
            List<Position> positions,
            Map<String, Double> currentPrices,
            ProfitAndLoss profitAndLoss,
            Map<String, Double> sectorExposure,
            RiskMetrics riskMetrics
    ) {

        System.out.println("===================================================================");
        System.out.println("                  PORTFOLIO RISK & P&L TRACKER");
        System.out.println("===================================================================");
        System.out.println();

        System.out.println("[1] ACTUAL POSITIONS");
        System.out.println("-------------------------------------------------------------------");
        System.out.printf("%-7s | %-11s | %-8s | %-10s | %-11s | %-12s%n",
                "Symbol", "Sector", "Quantity", "Average Cost", "Current Price", "Total Value");
        System.out.println("-------------------------------------------------------------------");

        double totalPortfolioValue = positions.stream()
                .mapToDouble(p -> p.totalQuantity() * currentPrices.getOrDefault(p.symbol(), 0.0))
                .sum();

        for (Position p : positions) {
            double currentPrice = currentPrices.getOrDefault(p.symbol(), 0.0);
            double totalValue = p.totalQuantity() * currentPrice;

            System.out.printf("%-7s | %-11s | %8d | %8.2f$  | %9.2f$   | %10.2f$%n",
                    p.symbol(),
                    p.sector(),
                    p.totalQuantity(),
                    p.averageCost(),
                    currentPrice,
                    totalValue);
        }

        System.out.println("-------------------------------------------------------------------");
        System.out.printf("VALEUR TOTALE DU PORTEFEUILLE : %.2f$%n%n", totalPortfolioValue);


        double realizedPnL = profitAndLoss.plRealized();
        double unrealizedPnL = profitAndLoss.plUnrealized();
        double totalPnL = realizedPnL + unrealizedPnL;

        System.out.println("[2] PERFORMANCES REPORT (P&L)");
        System.out.println("-------------------------------------------------------------------");
        System.out.printf("• Realized P&L   : %+8.2f$%n", realizedPnL);
        System.out.printf("• Unrealized P&L   : %+8.2f$%n", unrealizedPnL);
        System.out.println("-------------------------------------------------------------------");
        System.out.printf("-> P&L TOTAL                         : %+8.2f$  ", totalPnL);


        System.out.println("[3] SECTOR EXPOSURE");
        System.out.println("-------------------------------------------------------------------");

        sectorExposure.forEach((sector, value) -> {
            double percentage = (totalPortfolioValue > 0) ? (value / totalPortfolioValue) * 100 : 0.0;
            String progressBar = generateProgressBar(percentage);
            System.out.printf("• %-11s : %8.2f$  [%5.2f%%]  %s%n", sector, value, percentage, progressBar);
        });
        System.out.println();



        System.out.println("[4] RISKS METRICS");
        System.out.println("-------------------------------------------------------------------");
        System.out.printf("• Peak Portfolio Value  : %.2f$%n", riskMetrics.peak());
        System.out.printf("• Lowest Value (Trough) : %.2f$%n", riskMetrics.trough());
        System.out.printf("• Max Drawdown          : %.2f%%%n", riskMetrics.maxDrawdown());
        System.out.println("===================================================================");
    }

    private static String generateProgressBar(double percentage)
    {
        int totalBlocks = 30;
        int filledBlocks = (int) Math.round((percentage / 100.0) * totalBlocks);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < totalBlocks; i++) {
            if (i < filledBlocks) {
                sb.append("█");
            } else {
                sb.append("░");
            }
        }
        return sb.toString();
    }

}