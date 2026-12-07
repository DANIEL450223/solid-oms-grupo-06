public class OrderService {

    private final OrderRepository repository;

    private final DiscountCalculator discounts =
        new DiscountCalculator();

    private final OrderNotifier notifications =
        new OrderNotifier();

    private final InvoiceGenerator invoices =
        new InvoiceGenerator();

    public OrderService() {
        this(new MemoryOrderRepository());
    }

    public OrderService(OrderRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("Repository cannot be null");
        }
        this.repository = repository;
    }

    public long processOrder(Order order, Payment payment) {

        long amount = discounts.finalAmount(order);

        long collected = payment.pay(amount);

        repository.save(order);

        System.out.println(
            invoices.generateInvoice(order, amount, collected)
        );

        notifications.sendNotification(order);

        return collected;
    }

    public Order findOrder(String id) {
        return repository.find(id);
    }
}