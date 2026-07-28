package main;

import main.consol_input_output.*;
import main.domain.*;
import main.service.*;

import java.util.Scanner;

public class Main{

    public static void main(String[] args)
    {
        Scanner globalInputGetter = new Scanner(System.in);

        TradeService tradeService = new TradeService();

        int choiceMenu;
        choiceMenu = HomePage.homePage(globalInputGetter);

        switch (choiceMenu) {
            case 1:
                // Dashboard.printCurrentSituation();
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