/**
 * Stock - Concrete Tradable (stocks with trading hours)
 */
public class Stock extends Tradable {
    public Stock(String symbol, String name, double price) {
        super(symbol, name, price);
    }

    @Override
    public String getType() {
        return "STOCK";
    }

    public boolean canTradeNow() {
        // Stocks can only trade 9AM-6PM, Monday-Friday
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        int hour = now.getHour();
        int dayOfWeek = now.getDayOfWeek().getValue();

        return hour >= 9 && hour < 18 && dayOfWeek >= 1 && dayOfWeek <= 5;
    }
}
