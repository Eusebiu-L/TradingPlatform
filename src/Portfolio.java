import java.util.HashMap;
import java.util.Map;

/**
 * Portfolio - Composite Pattern (Container)
 * Holds user's assets and cash balance
 * Implements Observer to monitor price changes
 */
public class Portfolio implements Observer {
    private Map<String, PortfolioItem> items;
    private double balance;

    public Portfolio() {
        this.items = new HashMap<>();
        this.balance = 10000.0; // Initial balance $10,000
    }

    public void addItem(String symbol, Tradable tradable, int quantity, TradingStrategy strategy) {
        if (items.containsKey(symbol)) {
            items.get(symbol).addQuantity(quantity);
        } else {
            items.put(symbol, new PortfolioItem(tradable, quantity, strategy));
        }
    }

    public void removeItem(String symbol, int quantity) {
        PortfolioItem item = items.get(symbol);
        if (item != null) {
            item.removeQuantity(quantity);
            if (item.getQuantity() <= 0) {
                items.remove(symbol);
            }
        }
    }

    public PortfolioItem getItem(String symbol) {
        return items.get(symbol);
    }

    public Map<String, PortfolioItem> getItems() {
        return items;
    }

    public double getBalance() {
        return balance;
    }

    public void addBalance(double amount) {
        balance += amount;
    }

    public void deductBalance(double amount) {
        balance -= amount;
    }

    public double getTotalValue() {
        double total = balance;
        for (PortfolioItem item : items.values()) {
            total += item.getValue();
        }
        return total;
    }

    // Observer Pattern: Update when market prices change
    @Override
    public void update(Tradable tradable) {
        if (items.containsKey(tradable.getSymbol())) {
            System.out.println("[NOTIFICATION] " + tradable.getSymbol() + " price changed to $" + tradable.getPrice());
        }
    }
}
