public class FoodDelivery extends PaymentContext{

    FoodDelivery(PaymentStrategy paymentStrategy){
        this.paymentStrategy=paymentStrategy;
    }
    @Override
    public void sendNotification() {
        System.out.println("Payment successful, Your Delivery will reach soon!");
    }
}
