
public class Client {
    public static void main(String[] args){

        PaymentContext shopping=new Shopping(new UpiPaymentStrategy("toohi@123"));
        shopping.requestPayment(355);
        shopping.sendNotification();

        shopping.setPaymentStrategy(new CardPaymentStrategy("13424657876"));
        shopping.requestPayment(700);
        shopping.sendNotification();
    }
}
