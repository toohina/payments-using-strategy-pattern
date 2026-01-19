public abstract class PaymentContext {
    PaymentStrategy paymentStrategy;
    PaymentContext(){}
    public void setPaymentStrategy(PaymentStrategy paymentStrategy){
        this.paymentStrategy=paymentStrategy;
    }

    public void requestPayment(int amount){
        paymentStrategy.pay(amount);
    }

    public abstract void sendNotification();
}
