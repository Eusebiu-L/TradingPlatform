/**
 * DayTradingStrategy - Strategy Pattern Implementation
 * No fee for day trading
 */
public class DayTradingStrategy implements TradingStrategy {
    @Override
    public double applySellPrice(PortfolioItem item, double currentPrice) {
        return currentPrice; // No fee
    }

    @Override
    public String getStrategyName() {
        return "Day Trading";
    }
}
