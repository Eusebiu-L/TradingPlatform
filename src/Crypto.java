/**
 * Crypto - Concrete Tradable (cryptocurrencies trade 24/7)
 */
public class Crypto extends Tradable {
    public Crypto(String symbol, String name, double price) {
        super(symbol, name, price);
    }

    @Override
    public String getType() {
        return "CRYPTO";
    }

    public boolean canTradeNow() {
        // Crypto trades 24/7
        return true;
    }
}
