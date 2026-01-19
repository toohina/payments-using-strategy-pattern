public class Shopping extends PaymentContext{

    Shopping(PaymentStrategy paymentStrategy) {
        this.paymentStrategy=paymentStrategy;
    }

    @Override
    public void sendNotification() {
        System.out.println("Payment successful, thanks for Shopping");
    }
}
