import java.util.ArrayList;
import java.util.List;

/**
 * Broker - Command Pattern Invoker
 * Executes orders and maintains transaction history
 */
public class Broker {
    private List<Order> history;

    public Broker() {
        history = new ArrayList<>();
    }

    public void executeOrder(Order order) {
        order.execute();
        history.add(order);
    }

    public List<Order> getHistory() {
        return history;
    }

    public void printHistory() {
        System.out.println("\n--- Transaction History ---");
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        for (Order order : history) {
            System.out.println(order.getOrderDetails());
        }
    }
}
