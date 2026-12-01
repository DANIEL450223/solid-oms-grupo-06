public class OrderNotifier {

    private final NotificationService notifications =
        new EmailNotification();

    public void sendNotification(Order order) {
        notifications.sendEmail("Order confirmed: " + order.getId());
    }
}