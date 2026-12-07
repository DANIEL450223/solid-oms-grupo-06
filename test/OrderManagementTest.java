public class OrderManagementTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();
        Order regular = new Order("T1", 10000, "REGULAR");
        Order premium = new Order("T2", 20000, "PREMIUM");
        check("Regular discount", calculator.finalAmount(regular) == 9500);
        check("Premium discount", calculator.finalAmount(premium) == 18000);
        check("No discount", calculator.finalAmount(new Order("T3", 10000, "OTHER")) == 10000);
        OrderService service = new OrderService();
        check("Immediate payment", service.processOrder(regular, new CreditCardPayment()) == 9500);
        check("Deferred payment", service.processOrder(premium, new DeferredPayment()) == 0);
        check("Stored regular order", service.findOrder("T1") == regular);
        check("Stored deferred order", service.findOrder("T2") == premium);
        check("Unknown order", service.findOrder("missing") == null);

        // Descuento VIP del 20% (10000 centavos -> 8000 centavos)
        Order vip = new Order("T4", 10000, "VIP");
        check("VIP 20% discount", calculator.finalAmount(vip) == 8000);

        // Repositorio alternativo (guardar, recuperar y devolver null si no existe)
        OrderService altRepoService = new OrderService(new AlternativeOrderRepository());
        Order altOrder = new Order("T5", 10000, "VIP");
        check("Alternative repository payment", altRepoService.processOrder(altOrder, new CreditCardPayment()) == 8000);
        check("Alternative repository stored order", altRepoService.findOrder("T5") == altOrder);
        check("Alternative repository unknown order", altRepoService.findOrder("missing-alt") == null);

        System.out.println("Passed: " + passed);
    }
}