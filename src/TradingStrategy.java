/**
 * TradingStrategy - Strategy Pattern Interface
 * Defines how to calculate sell prices based on trading strategy
 */
public interface TradingStrategy {
    double applySellPrice(PortfolioItem item, double currentPrice);
    String getStrategyName();
}
