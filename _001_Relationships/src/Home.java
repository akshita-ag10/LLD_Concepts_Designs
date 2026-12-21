/*
COMPOSITION
Real-world examples
House -	Room
Order - OrderItem
Car - Engine
QuestionPaper - Question
Invoice - InvoiceLineItem
*/

import java.util.*;


class Room{

}
public class Home {

    Room room;

    Home(){
        room = new Room();
    }
}


// ------------TECHNICAL EXAMPLE-----------------

class OrderItem{
    private Long productId;
    private int quantity;
    private double price;

    OrderItem(Long productId, int quantity, double price){
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
    }

}

class Order{
    private Long orderId;
    private List<OrderItem> items;

    Order(){
        this.items = new ArrayList<>(); //COMPOSITION
    }

    public void addItems(Long productId, int quantity, double price){
        OrderItem item = new OrderItem(productId, quantity, price);
        items.add(item);
    }

}
