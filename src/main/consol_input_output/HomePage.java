package main.consol_input_output;

import java.util.Scanner;

public class HomePage{

    public static int homePage()
    {
        Scanner inputGetter = new Scanner(System.in);

        System.out.println("\n\n===================================================================");
        System.out.println("\t\tPORTFOLIO RISK & P&L TRACKER");
        System.out.println("===================================================================");

        System.out.println("\nWelcome back to your portfolio management system ! What do you want today ?");
        System.out.println("\t 1. I wanna see my entire current situation");
        System.out.println("\t 2. I wanna save a position selling");
        System.out.println("\t 3. I wanna save a new position buying");
        System.out.println("\t 4. Exit");

        int userChoiceMenu = inputGetter.nextInt();
        boolean isACorectChoice = verifyTheUserChoice(userChoiceMenu);
        while(!isACorectChoice && !inputGetter.hasNextInt())
        {
            System.out.println("Please enter a valid option(1-3) or 4 for exit");
            userChoiceMenu = inputGetter.nextInt();
            isACorectChoice = verifyTheUserChoice(userChoiceMenu);
        }

        inputGetter.close();
        return userChoiceMenu;
    }

    private static boolean verifyTheUserChoice(int userChoice)
    {
        int[] availableMenu = {1, 2, 3, 4};
        int startIndex = 0;
        int endIndex = availableMenu.length - 1;
        int middleIndex;

        while (startIndex <= endIndex)
        {
            middleIndex = (startIndex + endIndex)/2;
            if (availableMenu[middleIndex] == userChoice)
                return true;
            else if(availableMenu[middleIndex] > userChoice)
                endIndex = middleIndex - 1;
            else if (availableMenu[middleIndex] < userChoice)
                startIndex = middleIndex + 1;
        }

        return false;
    }
}