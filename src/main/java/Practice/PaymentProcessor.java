package Practice;

public class PaymentProcessor {
    void process(PaymentMethod method, int amount){
        System.out.println("Processing payment using " + method.name());
        method.pay(amount);
    }
}
