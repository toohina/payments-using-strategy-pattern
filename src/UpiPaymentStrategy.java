
public class UpiPaymentStrategy implements PaymentStrategy{

    String id;

    UpiPaymentStrategy(String id){
        this.id=id;
    }

    @Override
    public void pay(int amount) {
        System.out.println("Successful Withdrawal of Amount of Rs"+ amount+"  from upi id: "+ id);
    }
}
