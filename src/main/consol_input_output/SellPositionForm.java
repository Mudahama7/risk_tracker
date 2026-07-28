package main.consol_input_output;

import java.util.Scanner;
import java.util.Random;

import main.domain.Trade;

public class SellPositionForm {

    public static Trade fillTheForm(Scanner inputGetter) {

        System.out.println("\n=== SELL POSITION FORM ===");

        System.out.print("Enter ticker symbol to sell (e.g., AAPL): ");
        String symbol = inputGetter.nextLine().trim().toUpperCase();

        System.out.print("Enter sector (e.g., TECHNOLOGY): ");
        String sector = inputGetter.nextLine().trim().toUpperCase();

        System.out.print("Enter quantity to sell: ");
        while (!inputGetter.hasNextInt()) {
            System.out.print("Invalid input. Please enter a valid integer for quantity: ");
            inputGetter.next();
        }
        int quantity = inputGetter.nextInt();
        inputGetter.nextLine();

        System.out.print("Enter selling price per unit ($): ");
        while (!inputGetter.hasNextDouble()) {
            System.out.print("Invalid input. Please enter a valid price (e.g., 175.00): ");
            inputGetter.next();
        }
        double salePrice = inputGetter.nextDouble();

        String id = generateShortCode();
        return new Trade(id, symbol, sector, quantity, salePrice, "SELL");
    }

    private static String generateShortCode() {
        Random rand = new Random();
        int randomNumber = rand.nextInt(1000);
        String letter = "T";
        return String.format("%s%03d", letter, randomNumber);
    }

}