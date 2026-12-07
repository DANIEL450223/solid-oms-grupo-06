public class DiscountCalculator {

    private final DiscountPolicies policies =
        new DiscountPolicies();

    public long finalAmount(Order order) {

        DiscountPolicy policy =
            policies.getPolicy(order.getCustomerType());

        int percentage = policy.getPercentage();

        return order.getTotalCents()
            - order.getTotalCents() * percentage / 100;
    }
}