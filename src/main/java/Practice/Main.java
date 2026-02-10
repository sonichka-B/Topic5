package Practice;

public class Main {

    public static void main(String[] args) {
        System.out.println("Payment Processing System");
        PaymentMethod card = new CardPayment();
        PaymentMethod paypal = new PayPalPayment();

        PaymentProcessor processor = new PaymentProcessor();
        processor.process(card, 100);
        card.payWithFee(100, 5);

        processor.process(paypal, 200);
        paypal.payWithFee(200, 10);

        System.out.println("\nReport Generation System");
        ReportGenerator dailyReport = new DailyReport();
        dailyReport.generate();

        System.out.println("\nNotification System");
        MultiNotifier notifier = new MultiNotifier();
        notifier.send("This is a test notification.");
    }
}
