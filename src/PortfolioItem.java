/**
 * PortfolioItem - Component of Composite Pattern
 * Represents one holding in a portfolio
 */
public class PortfolioItem {
    private Tradable tradable;
    private int quantity;
    private TradingStrategy strategy;
    private long purchaseTimeMs; // For determining same-day trades

    public PortfolioItem(Tradable tradable, int quantity, TradingStrategy strategy) {
        this.tradable = tradable;
        this.quantity = quantity;
        this.strategy = strategy;
        this.purchaseTimeMs = System.currentTimeMillis();
    }

    public Tradable getTradable() {
        return tradable;
    }

    public int getQuantity() {
        return quantity;
    }

    public void addQuantity(int qty) {
        this.quantity += qty;
    }

    public void removeQuantity(int qty) {
        this.quantity -= qty;
    }

    public TradingStrategy getStrategy() {
        return strategy;
    }

    public boolean isSameDayTrade() {
        // Check if purchase and sale on same day
        long currentTimeMs = System.currentTimeMillis();
        long dayInMs = 24 * 60 * 60 * 1000;
        return (currentTimeMs - purchaseTimeMs) < dayInMs;
    }

    public double getValue() {
        return tradable.getPrice() * quantity;
    }
}
