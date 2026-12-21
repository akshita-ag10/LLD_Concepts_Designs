public class OpenClosedPrinciple2 {
    public static void main(String[] args) {
        PaymentService2 service = new PaymentService2();
        double amountPaid = service.pay(new CardGateway(), 55500.0);
    }

}

//-------WITHOUT OCP---------

class PaymentService{
    double pay(String paymentGateway, double amount){
        if(paymentGateway.equals("UPI")){
            // upi payment logic
            return amount;
        }else if(paymentGateway.equals("CARD")){
            // Card payment logic
            return amount;
        }else if(paymentGateway.equals("WALLET")){
            // Wallet payment logic
            return amount;
        }else if(paymentGateway.equals("CASH")){
            // Cash payment logic
            return amount;
        }
        return amount;
    }
}

//--------WITH OCP----
interface PaymentGateway{
    double pay(double amount);
}

class UPIGateway implements PaymentGateway{
    @Override
    public double pay(double amount){
        //UPI logic
        System.out.println("processing payment via UPI");
        return amount;
    }
}

class CardGateway implements PaymentGateway{
    @Override
    public double pay(double amount){
        //Card logic
        System.out.println("processing payment via Card");
        return amount;
    }
}

class WalletGateway implements PaymentGateway{
    @Override
    public double pay(double amount){
        //Wallet logic
        System.out.println("processing payment via in app Wallet");
        return amount;
    }
}

class PaymentService2{
    double pay(PaymentGateway gateway, double amount){
        return gateway.pay(amount);
    }
}

