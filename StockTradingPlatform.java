
import java.util.*;

public class StockTradingPlatform {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Market Stocks
        ArrayList<Stock> market = new ArrayList<>();
        market.add(new Stock("TCS", "Tata Consultancy Services", 3500));
        market.add(new Stock("INFY", "Infosys", 1500));
        market.add(new Stock("HDFC", "HDFC Bank", 1700));

        // User setup
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        User user = new User(name, 10000); // Start with ₹10,000

        while (true) {
            System.out.println("\n--- Stock Trading Platform ---");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Stocks:");
                    for (int i = 0; i < market.size(); i++) {
                        Stock s = market.get(i);
                        System.out.println((i + 1) + ". " + s.symbol + " - " + s.name + " @ ₹" + s.price);
                    }
                    break;

                case 2:
                    System.out.print("Enter stock number to buy: ");
                    int buyIndex = scanner.nextInt() - 1;
                    System.out.print("Enter quantity: ");
                    int buyQty = scanner.nextInt();
                    if (buyIndex >= 0 && buyIndex < market.size()) {
                        user.buyStock(market.get(buyIndex), buyQty);
                    } else {
                        System.out.println("Invalid stock selection.");
                    }
                    break;

                case 3:
                    System.out.print("Enter stock number to sell: ");
                    int sellIndex = scanner.nextInt() - 1;
                    System.out.print("Enter quantity: ");
                    int sellQty = scanner.nextInt();
                    if (sellIndex >= 0 && sellIndex < market.size()) {
                        user.sellStock(market.get(sellIndex), sellQty);
                    } else {
                        System.out.println("Invalid stock selection.");
                    }
                    break;

                case 4:
                    user.showPortfolio();
                    break;

                case 5:
                    System.out.println("Thank you for using Stock Trading Platform.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
