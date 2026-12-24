/*
This pattern is to ensure that obj creation is not done via client (main method)
The client should use the obj and Factory should create the object

* */

public class SimpleFactoryPattern {
    public static void main(String[] args) {
//        ShippingFactory factory = new ShippingFactory();
        Shipping shipping = ShippingFactory.createShipping("STANDARD");
        shipping.ship("Delhi");
    }
}

interface Shipping{
    void ship(String deliveryAddress);
}

class StandardShipping implements Shipping{
    @Override
    public void ship(String delAdd){
        System.out.println("Product shipped to : " + delAdd + ", with Standard Shipping.");
    }
}

class ExpressShipping implements Shipping{
    @Override
    public void ship(String delAdd){
        System.out.println("Product shipped to : " + delAdd + ", with Express Shipping.");
    }
}

class OneDayShipping implements Shipping{
    @Override
    public void ship(String delAdd){
        System.out.println("Product shipped to : " + delAdd + ", with OneDay Shipping.");
    }
}

class ShippingFactory{
    //lets have the createShipping method as Static, so that we need not to create the Shipping Factory obj first
    //however making this method as static is optional
    public static Shipping createShipping(String type){
        if(type.equals("STANDARD")){
            return new StandardShipping();
        }
        if(type.equals("EXPRESS")){
            return new ExpressShipping();
        }
        if(type.equals("ONEDAY")){
            return new OneDayShipping();
        }


        throw new IllegalArgumentException("Invalid Shipping Type");
    }
}
