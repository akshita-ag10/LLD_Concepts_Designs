/*
ISP is not specifically a solution for LSP violations.
They solve different problems:
- ISP prevents classes from being forced to implement methods they don't need.
- LSP ensures implementations can safely substitute their abstractions.
They often complement each other. Applying ISP can help prevent certain LSP violations, as below example demonstrates.

It says: Make small, focused interfaces. Multiple small interfaces
Classes implement only what they support, No exceptions, Safe substitution

Interfaces should be such that implementing classes should not implement unnecessary methods that they don't need

*/

public class I_InterfaceSegmentPrinciple {
}

//-------------LSP Correct design with ISP------------
interface OrderFulfilment{
    void fulfillOrder();
}

interface HomeDelivery extends OrderFulfilment{
    void deliverOrder();
}

class StandardDelivery2 implements HomeDelivery{
    public void fulfillOrder() {
        deliverOrder();
    }

    public void deliverOrder(){
        System.out.println("Standard Delivery");
    }
}

class ExpressDelivery implements HomeDelivery{
    public void fulfillOrder(){
        deliverOrder();
    }
    public void deliverOrder(){
        System.out.println("Express Delivery at address");
    }
}

class StorePickUp2 implements OrderFulfilment{
    public void fulfillOrder(){
        System.out.println("order has been handed to customer");
    }
}


//---------------EXAPMPLE 2 - ISP----------------
//-------------WITHOUT ISP-----------
interface FoodDeliveryOperations{
    void placeOrder();
    void trackOrder();
    void cancelOrder();

    void acceptDelivery();
    void updateDeliveryStatus();

    void acceptRestaurantOrder();
    void prepareFood();
}
//now when implementing a Customer class, it will break LSP
class Customer implements FoodDeliveryOperations {

    public void placeOrder() {}
    public void trackOrder() {}
    public void cancelOrder() {}
    public void acceptDelivery() {
        throw new UnsupportedOperationException();
    }
    public void updateDeliveryStatus() {
        throw new UnsupportedOperationException();
    }
    public void acceptRestaurantOrder() {
        throw new UnsupportedOperationException();
    }
    public void prepareFood() {
        throw new UnsupportedOperationException();
    }
}

//WITH ISP - CORRECT DESIGN
interface CustomerOperations{
    void placeOrder();
    void trackOrder();
    void cancelOrder();
}

interface DeliveryOperations{
    void acceptDelivery();
    void updatedDeliveryStatus();
}

interface RestaurantOperations{
    void acceptOrder();
    void prepareFood();
}

//now we have have separate implementations for
//Customer, Delivery Partner and Restaurant without breaking the ISP
