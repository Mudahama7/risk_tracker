package main.consol_input_output;

import java.util.Scanner;
import main.domain.Trade;
import java.util.Random;

public class BuyPositionForm {

    public static Trade fillTheForm() {
        Scanner inputGetter = new Scanner(System.in);

        System.out.println("\n=== BUY NEW POSITION FORM ===");

        System.out.print("Enter ticker symbol (e.g., AAPL): ");
        String symbol = inputGetter.nextLine().trim().toUpperCase();

        System.out.print("Enter sector (e.g., TECHNOLOGY): ");
        String sector = inputGetter.nextLine().trim().toUpperCase();

        System.out.print("Enter quantity bought: ");
        while (!inputGetter.hasNextInt()) {
            System.out.print("Invalid input. Please enter a valid integer for quantity: ");
            inputGetter.next();
        }
        int quantity = inputGetter.nextInt();

        System.out.print("Enter purchase price / average cost ($): ");
        while (!inputGetter.hasNextDouble()) {
            System.out.print("Invalid input. Please enter a valid price (e.g., 150.00): ");
            inputGetter.next();
        }
        double averageCost = inputGetter.nextDouble();

        System.out.println("-> Position successfully created for " + symbol + "!");

        String id = generateShortCode();
        inputGetter.close();
        return new Trade(id, symbol, sector, quantity, averageCost, "BUY");
    }

    private static String generateShortCode() {
        Random rand = new Random();
        int randomNumber = rand.nextInt(1000);
        return String.format("%c%03d", "T", randomNumber);
    }

}