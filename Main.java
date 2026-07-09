import java.util.Scanner;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Stock s1 = new Stock("TCS", 3500);
        Stock s2 = new Stock("Infosys", 1500);
        Stock s3 = new Stock("Wipro", 450);

        int tcs = 0, infosys = 0, wipro = 0;

        while (true) {
            System.out.println("\n--- Stock Trading Platform ---");
            System.out.println("1. Display Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Available Stocks:");
                    System.out.println("1. " + s1.name + " - Rs." + s1.price);
                    System.out.println("2. " + s2.name + " - Rs." + s2.price);
                    System.out.println("3. " + s3.name + " - Rs." + s3.price);
                    break;

                case 2:
                    System.out.print("Enter Stock Number (1-3): ");
                    int buy = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    if (buy == 1) tcs += qty;
                    else if (buy == 2) infosys += qty;
                    else if (buy == 3) wipro += qty;
                    else System.out.println("Invalid Stock!");

                    System.out.println("Stock Purchased Successfully.");
                    break;

                case 3:
                    System.out.print("Enter Stock Number (1-3): ");
                    int sell = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    qty = sc.nextInt();

                    if (sell == 1 && tcs >= qty) tcs -= qty;
                    else if (sell == 2 && infosys >= qty) infosys -= qty;
                    else if (sell == 3 && wipro >= qty) wipro -= qty;
                    else System.out.println("Not enough stocks!");

                    System.out.println("Transaction Completed.");
                    break;

                case 4:
                    System.out.println("\n--- Portfolio ---");
                    System.out.println("TCS: " + tcs + " shares");
                    System.out.println("Infosys: " + infosys + " shares");
                    System.out.println("Wipro: " + wipro + " shares");

                    double value = (tcs * s1.price) +
                                   (infosys * s2.price) +
                                   (wipro * s3.price);

                    System.out.println("Total Portfolio Value: Rs." + value);
                    break;

                case 5:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}