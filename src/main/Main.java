package main;

import main.consol_input_output.*;
import main.domain.*;
import main.service.*;
import main.util.CsvReader;

import java.util.Map;
import java.util.List;
import java.util.Scanner;
import java.io.IOException;

public class Main{

    public static void main(String[] args) throws IOException
    {
        CsvReader csvReader = new CsvReader();
        Scanner globalInputGetter = new Scanner(System.in);

        TradeService tradeService = new TradeService();
        PositionService positionService = new PositionService();
        ProfitAndLossService profitAndLossService = new ProfitAndLossService();

        List<Position> positions = positionService.loadPositions(tradeService.loadTrades());
        Map<String, Double> currentPrices = csvReader.readMarketPrices();
        ProfitAndLoss profitAndLoss = profitAndLossService.calculateProfitAndLoss(positions, currentPrices, tradeService.loadTrades());
        Map<String, Double> sectorExposure = positionService.calculateSectorExposure(positions, currentPrices);
        RiskMetrics riskMetrics = positionService.calculateRiskMetrics(positions, currentPrices);

        int choiceMenu = 0;
        choiceMenu = HomePage.homePage(globalInputGetter);

        switch (choiceMenu) {
            case 1:
                Dashboard.printCurrentSituation(
                        positions,
                        currentPrices,
                        profitAndLoss,
                        sectorExposure,
                        riskMetrics
                );
                break;
            case 2:
                Trade stockSold = SellPositionForm.fillTheForm(globalInputGetter);
                tradeService.saveTrades(stockSold);
                System.out.println("-> Sale order recorded successfully for " + stockSold.symbol() + "!");
                break;
            case 3:
                Trade stockBought = BuyPositionForm.fillTheForm(globalInputGetter);
                tradeService.saveTrades(stockBought);
                System.out.println("-> Purchase order recorded successfully for " + stockBought.symbol() + "!");
                break;
            default:
                System.out.println("Thanks for using our app ...");
                break;
        }

        globalInputGetter.close();

    }

}