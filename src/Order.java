/**
 * Order - Command Pattern Interface
 * Encapsulates a trading order (buy or sell) as an object
 */
public interface Order {
    void execute();
    String getOrderDetails();
}
