/*
Open Closed Principle says:
A class is open to extention but closed for modification

This is achieved using Abstraction and polymorphism

As our requirements may change in future, we don't want to change the existing live class code for that req change.
So, follow interface and dependancy injection ,
so that whenever new thing is needed, extend the interface to create new class as per the new requirement,
and insert obj of this new class created

 */


public class OpenClosedPrinciple {

}

//---------NOT FOLLOWING OCP-----------
class DiscountCalculator(){
    public double calculate(String DisType, double amount){
        if(DisType.equals("SEASONAL")){
            return amount * 0.10;
        }else if(DisType.equals("FESTIVE")){
            return amount * 0.20;
        }else if(DisType.equals("VIP")){
            return amount * 0.30;
        }else{
            return amount;
        }
    }
}

//--------- FOLLOWING OCP ----------
interface Discount{
    double calculateDiscount(double amount);

}

class SeasonalDiscount implements  Discount{
    @Override
     public double calculateDiscount(double amount) {
        return amount * 0.10;
    }
}

class FestiveDiscount implements Discount{
    @Override
    public double calculateDiscount(double amount){
        return amount * 0.20;
    }
}

class VIPDiscount implements Discount{
    @Override
    public double calculateDiscount(double amount){
        return amount * 0.30;
    }
}

class DiscountCalculator2 {
    double apply(Discount discount, double amount){ //when this method is called from main class, the required Discount object would be passed
        return discount.calculateDiscount(amount);
    }
}
