public class CardPaymentStrategy implements PaymentStrategy {

    String cardNo;

    CardPaymentStrategy(String cardNo){
        this.cardNo=cardNo;
    }

    @Override
    public void pay(int amount) {
        System.out.println( "Successful Withdrawal of Amount of Rs"+ amount+"  from Card Number: "+ cardNo);
    }

}
