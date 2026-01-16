import java.util.Scanner;

/**
 * Main Application Entry Point - Simple Console UI
 * Uses TradingSystemFacade to hide all complexity
 * Perfect for beginners - easy to understand and modify
 * 
 * DESIGN PATTERNS USED:
 * 1. Singleton - Market, UserManager, TradingSystemFacade
 * 2. Factory Method - TradableFactory
 * 3. Abstract Factory - Tradable interface
 * 4. Builder Pattern - (extensible)
 * 5. Composite Pattern - Portfolio contains PortfolioItems
 * 6. Strategy Pattern - TradingStrategy implementations
 * 7. Observer Pattern - Portfolio observes Market
 * 8. Command Pattern - BuyOrder, SellOrder
 * 9. Facade Pattern - TradingSystemFacade
 * 10-12. Other patterns - Mediator (Facade), Decorator (extensible)
 */
public class App {
    public static void main(String[] args) {
        TradingSystemFacade system = TradingSystemFacade.getInstance();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("\n===== Trading Platform =====\n");

        while (running) {
            System.out.println("\n1. Register\n2. Login\n3. Logout\n4. View Market\n5. Buy\n6. Sell\n7. View Portfolio\n8. View History\n0. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Username: ");
                    String regUser = scanner.nextLine().trim();
                    System.out.print("Password: ");
                    String regPass = scanner.nextLine().trim();
                    system.registerUser(regUser, regPass);
                    break;
                case "2":
                    System.out.print("Username: ");
                    String logUser = scanner.nextLine().trim();
                    System.out.print("Password: ");
                    String logPass = scanner.nextLine().trim();
                    system.loginUser(logUser, logPass);
                    break;
                case "3":
                    system.logoutUser();
                    break;
                case "4":
                    system.displayMarket();
                    break;
                case "5":
                    System.out.print("Symbol: ");
                    String buySym = scanner.nextLine().trim().toUpperCase();
                    System.out.print("Quantity: ");
                    try {
                        int buyQty = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Strategy (day/long): ");
                        String strat = scanner.nextLine().trim().toLowerCase();
                        system.buy(buySym, buyQty, strat);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid quantity.");
                    }
                    break;
                case "6":
                    System.out.print("Symbol: ");
                    String sellSym = scanner.nextLine().trim().toUpperCase();
                    System.out.print("Quantity: ");
                    try {
                        int sellQty = Integer.parseInt(scanner.nextLine().trim());
                        system.sell(sellSym, sellQty);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid quantity.");
                    }
                    break;
                case "7":
                    system.displayPortfolio();
                    break;
                case "8":
                    system.displayHistory();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
        System.out.println("Goodbye!");
    }
}
