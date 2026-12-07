public class PaymentContractTest {

    public static void main(String[] args) {

        verify(new CreditCardPayment(), "LSP-01", 10000);

        verify(new DeferredPayment(), "LSP-02", 0);
    }

    private static void verify(
            Payment payment, String id, long expected) {

        long amount = 10000;

        if (payment.pay(amount) != expected) {
            throw new AssertionError(
                id + ": payment contract"
            );
        }

        OrderService service = new OrderService();

        Order order = new Order(id, amount, "OTHER");

        long collected = service.processOrder(order, payment);

        if (collected != expected ||
                service.findOrder(id) != order) {

            throw new AssertionError(
                id + ": order processing"
            );
        }

        System.out.println(
            "PASS: " + id + " | collected=" + collected
        );
    }
}