/*
In Simple Factory Design Pattern,
If we introduce new shipping method, we would have to modify the existing ShippingFactory class by introducing new if-else condition
this voilates the OCP principle

Solution is Factory Pattern

There is one more concept - Abstract Factory Design Pattern, it is similar to Factory D. P.
You may check it and the diff between the two.
* */



public class FactoryPattern {
    public static void main(String[] args) {
        ShippingFactory2 factory2 = new StdShipFactory();
        Shipping2 shipServ = factory2.createShipping();
        shipServ.ship("Agra");
    }

}

interface Shipping2{
    void ship(String deliveryAddress);
}

class StandardShipping2 implements Shipping2{
    @Override
    public void ship(String delAdd){
        System.out.println("Product shipped to : " + delAdd + ", with Standard Shipping.");
    }
}

class ExpressShipping2 implements Shipping2{
    @Override
    public void ship(String delAdd){
        System.out.println("Product shipped to : " + delAdd + ", with Express Shipping.");
    }
}

class OneDayShipping2 implements Shipping2{
    @Override
    public void ship(String delAdd){
        System.out.println("Product shipped to : " + delAdd + ", with OneDay Shipping.");
    }
}

interface ShippingFactory2{
    Shipping2 createShipping();
}

class StdShipFactory implements ShippingFactory2{
    public Shipping2 createShipping(){
        return new StandardShipping2();
    }
}

class ExpShipFactory implements ShippingFactory2{
    public Shipping2 createShipping(){
        return new ExpressShipping2();
    }
}

class OneDayShipFactory implements ShippingFactory2{
    public Shipping2 createShipping(){
        return new OneDayShipping2();
    }
}


