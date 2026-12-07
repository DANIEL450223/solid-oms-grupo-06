public class NoDiscount implements DiscountPolicy {

    @Override
    public int getPercentage() {
        return 0;
    }
}