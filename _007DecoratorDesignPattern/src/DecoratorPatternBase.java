/*
    Problem without Decorator Pattern :
    If we need different combinations of things like loadbalancing, ratelimiting with main obj, we would have to create multiple classes
    like - LoadBalancingUPI, LoadBalancingCard, RateLimitingUPI, LoadBalancingRateUPI... etc, all combinations
    in future if some new logic is also introduced, many classed would have to be created to cover all possibilities

* */

/*
    Here, this is the main Decorator logic, now in this,
    to avoid code duplicacy (payment properties is present in all decorators) in decorator clases,
    we can create an abstract decorator class on top of all of the decorators class
    - see DecoratorPattern class
* */

//here we are directly creating the obj in main class, it should be actually taken care by Factory Design

public class DecoratorPatternBase {
    public static void main(String[] args) {
        Payment payment = new LoadBalancingDecorator(new CardPayment());
        payment.makePayment();

        Payment payment2 = new RateLimitterDecorator(new LoadBalancingDecorator(new UPIPayment()));
        payment2.makePayment();
    }
}

interface Payment{
    void makePayment();
}

class CardPayment implements Payment{
    @Override
    public void makePayment(){
        System.out.println("Paying via Card..");
    }
}
class UPIPayment implements Payment{
    @Override
    public void makePayment() {
        System.out.println("Paying via UPI..");
    }
}

//now we need decorators for it, so decorators will have both is-a and has-a relationship with Payment
//is-a is needed so that after decorator also, it is payment only and can be passed in the constructor of other decorator
//has-a is needed so that it can call makePayment method of the class (of payment type) it is decorating.

class RateLimitterDecorator implements Payment{
    Payment payment;
//    RateLimitter rateLim;

    RateLimitterDecorator(Payment p){
        this.payment = p;
    }

    @Override
    public void makePayment(){
        //rate-limitting logic
        //we may have a rate limitter obj in this class and use it to call rate limitting logic
//        rateLim.limitrate();
        System.out.println("Rate limiting logic.... ");

        payment.makePayment();

    }
}

class LoadBalancingDecorator implements Payment{
    Payment payment;
     LoadBalancingDecorator(Payment p){
         this.payment = p;
     }

     @Override
    public void makePayment(){
         System.out.println("Load Balancing logic....");
         payment.makePayment();
     }
}

class RetryLogicDecorator implements Payment{
    Payment payment;
    RetryLogicDecorator(Payment p){
        this.payment = p;
    }

    @Override
    public void makePayment(){
        System.out.println("Retry logic... ");

    }
}

