/**
 * LongTermStrategy - Strategy Pattern Implementation
 * 5% fee if sold same day, no fee if held longer
 */
public class LongTermStrategy implements TradingStrategy {
    @Override
    public double applySellPrice(PortfolioItem item, double currentPrice) {
        if (item.isSameDayTrade()) {
            return currentPrice * 0.95; // 5% fee for same-day
        }
        return currentPrice; // No fee for holding longer
    }

    @Override
    public String getStrategyName() {
        return "Long Term Investing";
    }
}
