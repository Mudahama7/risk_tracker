package main;

import main.consol_input_output.*;
import main.domain.*;

public class Main{

    public static void main(String[] args)
    {
        int choiceMenu;
        choiceMenu = HomePage.homePage();

        switch (choiceMenu) {
            case 1:
                Dashboard.printCurrentSituation();
                break;
            case 2:
                SellPositionForm.sellPosition();
                //logic of
                break;
            case 3:
                BuyPositionForm.buyNewPosition();
                break;
            default:
                System.out.println("Thanks for using our app ...");
                break;
        }

    }

}