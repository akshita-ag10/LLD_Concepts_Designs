public class DecoratorPattern {
    public static void main(String[] args) {
        Payment2 p1 = new LoadBalancingDecorator2(new RateLimitterDecorator2(new CardPayment2()));
        p1.makePayment();
    }
}

interface Payment2{
    void makePayment();
}

class CardPayment2 implements Payment2{
    @Override
    public void makePayment(){
        System.out.println("Card Payment");
    }
}
class UPIPayment2 implements Payment2{
    @Override
    public void makePayment(){
        System.out.println("UPI Payment");
    }
}

//Decorators
//making this class abstract, b/c we don't want to implement makePayment() method in this
//it's not mandatory, we can implement makePayment() here and then child decorators can override it.
abstract class PaymentDecorator implements Payment2{
    protected Payment2 payment;
    PaymentDecorator(Payment2 p){
        this.payment = p;
    }
}

class RateLimitterDecorator2 extends PaymentDecorator {

    RateLimitterDecorator2(Payment2 p){
        super(p);
    }

    @Override
    public void makePayment() {
        System.out.println("Rate Limiting Logic...");
        payment.makePayment();
    }
}

class LoadBalancingDecorator2 extends PaymentDecorator{

    LoadBalancingDecorator2(Payment2 p){
        super(p);
    }

    @Override
    public void makePayment() {
        System.out.println("Load Balancing logic...");
        payment.makePayment();
    }
}


