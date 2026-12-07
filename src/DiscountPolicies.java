import java.util.HashMap;
import java.util.Map;

public class DiscountPolicies {

    private final Map<String, DiscountPolicy> policies =
        new HashMap<>();

    public DiscountPolicies() {
        policies.put("REGULAR", new RegularDiscount());
        policies.put("PREMIUM", new PremiumDiscount());
        policies.put("OTHER", new NoDiscount());
        policies.put("VIP", new VipDiscount());
    }

    public DiscountPolicy getPolicy(String customerType) {
        return policies.getOrDefault(
            customerType, new NoDiscount()
        );
    }
}