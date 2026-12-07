public class DiscountPolicyTest {

    public static void main(String[] args) {

        DiscountCalculator calculator =
            new DiscountCalculator();

        check(calculator, "REGULAR", 9500);
        check(calculator, "PREMIUM", 9000);
        check(calculator, "OTHER", 10000);
        check(calculator, "VIP", 8000);
    }

    private static void check(
            DiscountCalculator calculator,
            String type,
            long expected) {

        Order order = new Order(
            "TEST-" + type, 10000, type
        );

        long actual = calculator.finalAmount(order);

        if (actual != expected) {
            throw new AssertionError(type + ": " + actual);
        }

        System.out.println(
            "PASS: " + type + " = " + actual + " cents"
        );
    }
}