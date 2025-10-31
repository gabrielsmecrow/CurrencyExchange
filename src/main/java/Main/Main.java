package Main;

import Services.Exchange;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String fromCurrency = "BRL";
        String toCurrency = "";
        double amount = 0.0;
        int choice = 0;

        while (true) {
            System.out.println("Welcome to Currency Exchange!\n");

            System.out.println("Select the currency to convert:");
            System.out.println("1 - Real to USA Dollar");
            System.out.println("2 - Real to Canadian Dollar");
            System.out.println("3 - Real to Euro");
            System.out.println("4 - Real to South Korean Won");
            System.out.println("5 - Real to Argentine Peso");
            System.out.println("6 - Real to Bolivian Boliviano");
            System.out.println("7 - Exit");
            System.out.println();
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 7) {
                System.out.println("Thanks for participate!");
                break;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter the amount to be converted: ");
                    amount = sc.nextDouble();
                    toCurrency = "USD";
                    break;
                case 2:
                    System.out.print("Enter the amount to be converted: ");
                    amount = sc.nextDouble();
                    toCurrency = "CAD";
                    break;
                case 3:
                    System.out.print("Enter the amount to be converted: ");
                    amount = sc.nextDouble();
                    toCurrency = "EUR";
                    break;
                case 4:
                    System.out.print("Enter the amount to be converted: ");
                    amount = sc.nextDouble();
                    toCurrency = "KRW";
                    break;
                case 5:
                    System.out.print("Enter the amount to be converted: ");
                    amount = sc.nextDouble();
                    toCurrency = "ARS";
                    break;
                case 6:
                    System.out.print("Enter the amount to be converted: ");
                    amount = sc.nextDouble();
                    toCurrency = "BOB";
                    break;
                default:
                    System.out.println("Invalid option!\n");
                    continue;
            }

            try {

                Exchange exchange = new Exchange(fromCurrency, toCurrency, amount);
                String result = exchange.result();

                System.out.printf("%.2f %s = %s %s%n \n", amount, fromCurrency, result, toCurrency);
            }
            catch (Exception e) {
                System.out.println("Error during conversion" + e.getMessage() + "\n");
            }
        }

        sc.close();
    }
}

