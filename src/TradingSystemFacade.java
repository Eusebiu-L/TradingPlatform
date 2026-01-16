import java.util.Map;

/**
 * TradingSystemFacade - Facade Pattern
 * Simplifies complex subsystem interactions
 * Hides Market, UserManager, Broker complexity from UI
 */
public class TradingSystemFacade {
    private static TradingSystemFacade instance;
    private Market market;
    private UserManager userManager;
    private Broker broker;

    private TradingSystemFacade() {
        market = Market.getInstance();
        userManager = UserManager.getInstance();
        broker = new Broker();
        initializeMarket();
    }

    public static synchronized TradingSystemFacade getInstance() {
        if (instance == null) {
            instance = new TradingSystemFacade();
        }
        return instance;
    }

    private void initializeMarket() {
        // Initialize with pre-loaded assets
        market.addTradable(TradableFactory.createTradable("stock", "AAPL", "Apple", 150.0), 5000);
        market.addTradable(TradableFactory.createTradable("stock", "GOOGL", "Google", 140.0), 3000);
        market.addTradable(TradableFactory.createTradable("stock", "MSFT", "Microsoft", 380.0), 2000);
        market.addTradable(TradableFactory.createTradable("stock", "AMZN", "Amazon", 170.0), 1500);
        market.addTradable(TradableFactory.createTradable("crypto", "BTC", "Bitcoin", 45000.0), 100);
        market.addTradable(TradableFactory.createTradable("crypto", "ETH", "Ethereum", 2500.0), 500);
    }

    // User Management
    public void registerUser(String username, String password) {
        userManager.register(username, password);
    }

    public boolean loginUser(String username, String password) {
        return userManager.login(username, password);
    }

    public void logoutUser() {
        userManager.logout();
    }

    public User getCurrentUser() {
        return userManager.getCurrentUser();
    }

    // Trading Operations
    public void buy(String symbol, int quantity, String strategyType) {
        User user = getCurrentUser();
        if (user == null) {
            System.out.println("Please login first.");
            return;
        }

        Tradable t = market.getTradable(symbol);
        if (t == null) {
            System.out.println("Asset not found: " + symbol);
            return;
        }

        TradingStrategy strategy;
        if (strategyType.equalsIgnoreCase("day")) {
            strategy = new DayTradingStrategy();
        } else {
            strategy = new LongTermStrategy();
        }

        // Subscribe portfolio to market updates (Observer pattern)
        market.addObserver(user.getPortfolio());

        Order order = new BuyOrder(user, t, quantity, strategy);
        broker.executeOrder(order);
    }

    public void sell(String symbol, int quantity) {
        User user = getCurrentUser();
        if (user == null) {
            System.out.println("Please login first.");
            return;
        }

        Tradable t = market.getTradable(symbol);
        if (t == null) {
            System.out.println("Asset not found: " + symbol);
            return;
        }

        Order order = new SellOrder(user, t, quantity);
        broker.executeOrder(order);
    }

    // Display Methods
    public void displayMarket() {
        System.out.println("\n--- Market ---");
        for (Map.Entry<String, Tradable> entry : market.getAllTradables().entrySet()) {
            System.out.println(entry.getValue() + " | Available: " + market.getQuantity(entry.getKey()));
        }
    }

    public void displayPortfolio() {
        User user = getCurrentUser();
        if (user == null) {
            System.out.println("Please login first.");
            return;
        }

        System.out.println("\n--- Portfolio for " + user.getUsername() + " ---");
        Portfolio portfolio = user.getPortfolio();
        System.out.println("Cash Balance: $" + String.format("%.2f", portfolio.getBalance()));

        if (portfolio.getItems().isEmpty()) {
            System.out.println("No holdings yet.");
        } else {
            for (Map.Entry<String, PortfolioItem> entry : portfolio.getItems().entrySet()) {
                PortfolioItem item = entry.getValue();
                System.out.println(item.getTradable().getName() + ": " + item.getQuantity() + 
                    " (" + item.getStrategy().getStrategyName() + ") - Value: $" + 
                    String.format("%.2f", item.getValue()));
            }
        }

        System.out.println("Total Portfolio Value: $" + String.format("%.2f", portfolio.getTotalValue()));
    }

    public void displayHistory() {
        broker.printHistory();
    }

    // Price Updates (Decorator pattern can extend this)
    public void updatePrice(String symbol, double newPrice) {
        market.updatePrice(symbol, newPrice);
    }
}
