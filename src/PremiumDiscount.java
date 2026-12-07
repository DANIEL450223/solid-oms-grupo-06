public class PremiumDiscount implements DiscountPolicy {

    @Override
    public int getPercentage() {
        return 10;
    }
}