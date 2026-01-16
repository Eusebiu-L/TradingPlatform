/**
 * Observer Interface - Observer Pattern
 * Notifies observers when prices change
 */
public interface Observer {
    void update(Tradable tradable);
}
