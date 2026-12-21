/*
LSP says: Child clas obj should be able to replace the obj of parent class, without breaking the behaviour.
Sub clases should extend the capability of the parent class and not narrow it down.
When replacing one child object with another of same parent (in ploymorphism), it should work properly.
LSP ensures that replacing a parent with a child never breaks behavior.

The next principle, I - Interface Segment Principle is the solution when LSP is not being achieved
*/

public class LSP_LiskovSubstitutionPrinciple {

}


//-----Without LSP – Problematic design--------
class Delivery{
    public void orderDelivery(String address){
        System.out.println("order is delivered at address : " + address);
    }
}

class StandardDelivery extends Delivery{
    @Override
    public void orderDelivery(String address){
        System.out.println("order is Standard delivered at address : " + address);
    }
}

class StorePickUp extends Delivery{
    @Override
    public void orderDelivery(String address){ //CODE WILL BREAK HERE in PRODUCTION
        throw new UnsupportedOperationException("Store pickup does not deliver");
    }

}



