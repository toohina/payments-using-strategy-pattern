public class NetBankingPaymentStrategy implements PaymentStrategy{

    String bankName;

    NetBankingPaymentStrategy(String bankName){
        this.bankName=bankName;
    }

    @Override
    public void pay(int amount) {
        System.out.println("Successful Withdrawal of Amount of Rs"+ amount+"  from Bank: "+ bankName);
    }

}
