import java.util.Scanner;

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 10000;
        int shares = 0;
        double stockPrice = 500;

        while (true) {

            System.out.println("\n=== Stock Trading Platform ===");
            System.out.println("1. View Stock Price");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Current Stock Price: ₹" + stockPrice);
                    break;

                case 2:
                    System.out.print("Number of shares to buy: ");
                    int buy = sc.nextInt();

                    double buyCost = buy * stockPrice;

                    if (buyCost <= balance) {
                        balance -= buyCost;
                        shares += buy;
                        System.out.println("Stock purchased successfully.");
                    } else {
                        System.out.println("Insufficient balance.");
                    }
                    break;

                case 3:
                    System.out.print("Number of shares to sell: ");
                    int sell = sc.nextInt();

                    if (sell <= shares) {
                        shares -= sell;
                        balance += sell * stockPrice;
                        System.out.println("Stock sold successfully.");
                    } else {
                        System.out.println("Not enough shares.");
                    }
                    break;

                case 4:
                    System.out.println("Balance: ₹" + balance);
                    System.out.println("Shares Owned: " + shares);
                    System.out.println("Portfolio Value: ₹" +
                            (balance + shares * stockPrice));
                    break;

                case 5:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}