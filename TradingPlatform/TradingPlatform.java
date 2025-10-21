import java.util.*;

public class TradingPlatform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample stock market data
        Map<String, Stock> market = new HashMap<>();
        market.put("AAPL", new Stock("AAPL", "Apple Inc.", 170.5));
        market.put("GOOG", new Stock("GOOG", "Alphabet Inc.", 132.8));
        market.put("TSLA", new Stock("TSLA", "Tesla Motors", 240.2));

        // Create a user
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        User user = new User(name, 1000.0); // starting with $1000

        while (true) {
            System.out.println("\n=== STOCK TRADING MENU ===");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("\nAvailable Stocks:");
                for (Stock s : market.values())
                    System.out.println(s.symbol + " - " + s.name + " - $" + s.price);

            } else if (choice == 2) {
                System.out.print("Enter stock symbol to buy: ");
                String symbol = sc.next().toUpperCase();
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();

                if (market.containsKey(symbol)) {
                    double cost = qty * market.get(symbol).price;
                    if (cost <= user.balance) {
                        user.balance -= cost;
                        user.portfolio.addStock(symbol, qty);
                        System.out.println("Bought " + qty + " shares of " + symbol + " for $" + cost);
                    } else {
                        System.out.println("❌ Not enough balance!");
                    }
                } else {
                    System.out.println("❌ Invalid stock symbol!");
                }

            } else if (choice == 3) {
                System.out.print("Enter stock symbol to sell: ");
                String symbol = sc.next().toUpperCase();
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();

                if (user.portfolio.holdings.containsKey(symbol)) {
                    double earnings = qty * market.get(symbol).price;
                    user.balance += earnings;
                    user.portfolio.removeStock(symbol, qty);
                    System.out.println("Sold " + qty + " shares of " + symbol + " for $" + earnings);
                } else {
                    System.out.println("❌ You don't own that stock!");
                }

            } else if (choice == 4) {
                System.out.println("Balance: $" + user.balance);
                user.portfolio.displayPortfolio(market);

            } else if (choice == 5) {
                System.out.println("Exiting... Goodbye!");
                break;

            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
