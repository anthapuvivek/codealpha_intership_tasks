import java.util.*;

public class Portfolio {
    Map<String, Integer> holdings = new HashMap<>();

    void addStock(String symbol, int qty) {
        holdings.put(symbol, holdings.getOrDefault(symbol, 0) + qty);
    }

    void removeStock(String symbol, int qty) {
        if (holdings.containsKey(symbol)) {
            int remaining = holdings.get(symbol) - qty;
            if (remaining <= 0) holdings.remove(symbol);
            else holdings.put(symbol, remaining);
        }
    }

    void displayPortfolio(Map<String, Stock> market) {
        System.out.println("\n=== Your Portfolio ===");
        double totalValue = 0;
        for (String sym : holdings.keySet()) {
            int qty = holdings.get(sym);
            double value = qty * market.get(sym).price;
            totalValue += value;
            System.out.println(sym + " - " + qty + " shares - Value: $" + value);
        }
        System.out.println("Total Portfolio Value: $" + totalValue);
    }
}
