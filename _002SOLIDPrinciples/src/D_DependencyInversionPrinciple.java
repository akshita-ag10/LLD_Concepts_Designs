/*
It says that classes should not be tightly coupled
We should use Interface reference in target class, class should depend on Interfaces, rather than concrete classes

 High-level modules (target class) should not depend on low-level modules.
 Both should depend on abstractions.
 Don't use concrete classes as a field, instead use interfaces/higher Level Module.

*/


import javax.management.NotificationFilter;



//-----------NOTIFICATION SYSTEM EXAMPLE---------
//-----------WITHOUT DIP-------------------------
class EmailService2{
    public void sendEmail(String msg){
        System.out.println("sending email: " + msg);
    }
}

class OrderService{
    private EmailService2 service = new EmailService2(); //Tight coupling
    public void placeOrder(){
        System.out.println("order placed..");
        service.sendEmail("Your order has been placed");
    }
}
//problem here - in the future, if req changes to send noti through SMS, we would have to modify the OrderService class

//---------Correct Design - with DIP-------------
interface NotificationService{
    void sendNotification(String msg);
}

class EmailService3 implements NotificationService{
    public void sendNotification(String msg){
        System.out.println("sending email: " + msg);
    }
}
class SMSService implements NotificationService{
    public void sendNotification(String msg){
        System.out.println("sending sms: " + msg);
    }
}
class WhatsAppService implements NotificationService {
    public void sendNotification(String message) {
        System.out.println("Sending WhatsApp: " + message);
    }
}

//make order service depend on interface instead of a concrete class
class OrderService2{
    private final NotificationService notiServ;

    public OrderService2(NotificationService service){
        this.notiServ = service;
    }

    public void placeOrder(){
        System.out.println("order placed... ");
        notiServ.sendNotification("your order has been placed");
    }
}

public class D_DependencyInversionPrinciple {
    public static void main(String[] args) {
        OrderService2 orderServ = new OrderService2(new SMSService());
        orderServ.placeOrder();
    }

}

