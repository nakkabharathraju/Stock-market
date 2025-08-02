import java.util.*;
public class User {
    String username;
    double balance;
    ArrayList<Holding> portfolio = new ArrayList<>();

    User(String username, double balance) {
        this.username = username;
        this.balance = balance;
    }

    void buyStock(Stock stock, int quantity) {
        double cost = stock.price * quantity;
        if (balance >= cost) {
            balance -= cost;
            boolean found = false;
            for (Holding h : portfolio) {
                if (h.stock.symbol.equals(stock.symbol)) {
                    h.quantity += quantity;
                    found = true;
                    break;
                }
            }
            if (!found) {
                portfolio.add(new Holding(stock, quantity));
            }
            System.out.println("Successfully bought " + quantity + " shares of " + stock.symbol);
        } else {
            System.out.println("Insufficient balance to buy.");
        }
    }

    void sellStock(Stock stock, int quantity) {
        for (Holding h : portfolio) {
            if (h.stock.symbol.equals(stock.symbol)) {
                if (h.quantity >= quantity) {
                    h.quantity -= quantity;
                    balance += stock.price * quantity;
                    System.out.println("Successfully sold " + quantity + " shares of " + stock.symbol);
                    if (h.quantity == 0) {
                        portfolio.remove(h);
                    }
                    return;
                } else {
                    System.out.println("Not enough shares to sell.");
                    return;
                }
            }
        }
        System.out.println("Stock not found in portfolio.");
    }

    void showPortfolio() {
        System.out.println("\n--- Portfolio of " + username + " ---");
        for (Holding h : portfolio) {
            System.out.println(h.stock.symbol + " - " + h.quantity + " shares @ ₹" + h.stock.price);
        }
        System.out.printf("Total Balance: ₹%.2f\n", balance);
    }
}
