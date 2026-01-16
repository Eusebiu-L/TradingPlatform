/**
 * BuyOrder - Command Pattern Implementation
 * Encapsulates a buy request and executes it
 */
public class BuyOrder implements Order {
    private User user;
    private Tradable tradable;
    private int quantity;
    private TradingStrategy strategy;
    private double executedPrice;
    private long timestamp;

    public BuyOrder(User user, Tradable tradable, int quantity, TradingStrategy strategy) {
        this.user = user;
        this.tradable = tradable;
        this.quantity = quantity;
        this.strategy = strategy;
        this.timestamp = System.currentTimeMillis();
    }

    @Override
    public void execute() {
        Market market = Market.getInstance();
        double totalCost = tradable.getPrice() * quantity;

        // Validate
        if (user.getPortfolio().getBalance() < totalCost) {
            System.out.println("Insufficient balance. Need $" + totalCost + ", have $" + user.getPortfolio().getBalance());
            return;
        }

        if (market.getQuantity(tradable.getSymbol()) < quantity) {
            System.out.println("Not enough quantity in market.");
            return;
        }

        if (tradable instanceof Stock && !((Stock) tradable).canTradeNow()) {
            System.out.println("Stocks can only be traded 9AM-6PM, Mon-Fri.");
            return;
        }

        // Execute
        user.getPortfolio().deductBalance(totalCost);
        user.getPortfolio().addItem(tradable.getSymbol(), tradable, quantity, strategy);
        market.updateQuantity(tradable.getSymbol(), -quantity);
        this.executedPrice = tradable.getPrice();

        System.out.println("BUY executed: " + quantity + " " + tradable.getSymbol() + " @ $" + executedPrice);
    }

    @Override
    public String getOrderDetails() {
        return "BUY: " + quantity + " " + tradable.getSymbol() + " @ $" + executedPrice + " (" + strategy.getStrategyName() + ")";
    }

    public double getExecutedPrice() {
        return executedPrice;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
