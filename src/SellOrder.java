/**
 * SellOrder - Command Pattern Implementation
 * Encapsulates a sell request and executes it
 */
public class SellOrder implements Order {
    private User user;
    private Tradable tradable;
    private int quantity;
    private double executedPrice;
    private long timestamp;

    public SellOrder(User user, Tradable tradable, int quantity) {
        this.user = user;
        this.tradable = tradable;
        this.quantity = quantity;
        this.timestamp = System.currentTimeMillis();
    }

    @Override
    public void execute() {
        Market market = Market.getInstance();
        Portfolio portfolio = user.getPortfolio();
        PortfolioItem item = portfolio.getItem(tradable.getSymbol());

        // Validate
        if (item == null || item.getQuantity() < quantity) {
            System.out.println("You don't have enough " + tradable.getSymbol() + " to sell.");
            return;
        }

        if (tradable instanceof Stock && !((Stock) tradable).canTradeNow()) {
            System.out.println("Stocks can only be traded 9AM-6PM, Mon-Fri.");
            return;
        }

        // Calculate sell price with strategy
        TradingStrategy strategy = item.getStrategy();
        double sellPrice = strategy.applySellPrice(item, tradable.getPrice());
        double totalRevenue = sellPrice * quantity;

        // Execute
        portfolio.removeItem(tradable.getSymbol(), quantity);
        portfolio.addBalance(totalRevenue);
        market.updateQuantity(tradable.getSymbol(), quantity);
        this.executedPrice = sellPrice;

        System.out.println("SELL executed: " + quantity + " " + tradable.getSymbol() + " @ $" + executedPrice);
    }

    @Override
    public String getOrderDetails() {
        return "SELL: " + quantity + " " + tradable.getSymbol() + " @ $" + executedPrice;
    }

    public double getExecutedPrice() {
        return executedPrice;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
