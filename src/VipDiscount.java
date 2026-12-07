public class VipDiscount implements DiscountPolicy {

    @Override
    public int getPercentage() {
        return 20;
    }
}