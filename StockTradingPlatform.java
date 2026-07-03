import java.util.Scanner;

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] stockNames = {"Apple", "Tesla", "Google", "Microsoft", "Amazon"};
        double[] stockPrices = {180, 250, 150, 320, 140};
        int[] portfolio = {0, 0, 0, 0, 0};

        double wallet = 10000;

        int choice = 0;

        do {

            System.out.println("\n======================================");
            System.out.println("      STOCK TRADING PLATFORM");
            System.out.println("======================================");
            System.out.printf("Wallet Balance : $%.2f%n", wallet);

            System.out.println("\n1. View Available Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nAvailable Stocks");
                    System.out.println("----------------------------------------");
                    System.out.printf("%-5s %-15s %-10s%n", "No", "Stock", "Price");

                    for (int i = 0; i < stockNames.length; i++) {
                        System.out.printf("%-5d %-15s $%.2f%n",
                                i + 1,
                                stockNames[i],
                                stockPrices[i]);
                    }

                    break;

                case 2:

                    System.out.println("\nBuy Stock");

                    for (int i = 0; i < stockNames.length; i++) {
                        System.out.printf("%d. %s ($%.2f)%n",
                                i + 1,
                                stockNames[i],
                                stockPrices[i]);
                    }

                    System.out.print("Select Stock Number: ");
                    int buyChoice = sc.nextInt();

                    if (buyChoice < 1 || buyChoice > stockNames.length) {
                        System.out.println("Invalid stock.");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();

                    double cost = stockPrices[buyChoice - 1] * buyQty;

                    if (cost <= wallet) {

                        wallet -= cost;
                        portfolio[buyChoice - 1] += buyQty;

                        System.out.println("Stock purchased successfully!");

                    } else {

                        System.out.println("Insufficient balance!");

                    }

                    break;

                case 3:

                    System.out.println("\nSell Stock");

                    for (int i = 0; i < stockNames.length; i++) {

                        System.out.println((i + 1) + ". "
                                + stockNames[i]
                                + " (Owned: "
                                + portfolio[i] + ")");

                    }

                    System.out.print("Select Stock Number: ");
                    int sellChoice = sc.nextInt();

                    if (sellChoice < 1 || sellChoice > stockNames.length) {
                        System.out.println("Invalid stock.");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    if (sellQty <= portfolio[sellChoice - 1]) {

                        portfolio[sellChoice - 1] -= sellQty;

                        wallet += stockPrices[sellChoice - 1] * sellQty;

                        System.out.println("Stock sold successfully!");

                    } else {

                        System.out.println("You don't own enough shares!");

                    }

                    break;

                case 4:

                    System.out.println("\nYour Portfolio");
                    System.out.println("----------------------------------------");

                    boolean empty = true;

                    for (int i = 0; i < stockNames.length; i++) {

                        if (portfolio[i] > 0) {

                            System.out.printf("%-15s %d Shares%n",
                                    stockNames[i],
                                    portfolio[i]);

                            empty = false;
                        }
                    }

                    if (empty) {
                        System.out.println("No stocks purchased yet.");
                    }

                    break;

                case 5:

                    System.out.println("\nThank you for using the Stock Trading Platform!");

                    break;

                default:

                    System.out.println("Invalid choice!");

            }

        } while (choice != 5);

        sc.close();
    }
}