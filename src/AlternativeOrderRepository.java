import java.util.LinkedHashMap;
import java.util.Map;

public class AlternativeOrderRepository implements OrderRepository {
    private final Map<String, Order> orders = new LinkedHashMap<>();

    @Override
    public void save(Order order) {
        orders.put(order.getId(), order);
    }

    @Override
    public Order find(String id) {
        return orders.get(id);
    }
}