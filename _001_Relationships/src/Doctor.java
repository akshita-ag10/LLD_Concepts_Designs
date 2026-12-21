/*
ASSOCIATION - object is NOT initialized or created in the constructor of other object.
Association does not require both objects to store references to each other. A method parameter can represent a temporary association;
a field reference represents a more persistent association.

Real-world examples
Customer - Bank
Doctor - Patient
Teacher - Student
User - PaymentGateway
Driver - Vehicle
 */

import java.util.*;

//----UNI - DIRECTIONAL & TEMPORARY ASSOCIATION ---------
class Patient{
    private String name;

    public String getName(){
        return this.name;
    }

}

public class Doctor {
    private String name;

    Doctor(String name){
        this.name = name;
    }

    public void treats(Patient p){
        System.out.println("Doctor " + name + " treats " + p.getName());
    }

}


//------ BI - DIRECTIONAL & PERSISTENT ASSOCIATION
class Patient2{
    private String name;
    private Doctor2 doc;

    public Patient2(String name){
        this.name = name;
    }

    public void assignDoctor(Doctor2 dr){
        this.doc = dr;
        dr.addPatient(this);
    }
}

class Doctor2{
    private String name;
    private List<Patient2> patients = new ArrayList<>();

    Doctor2(String name){
        this.name = name;
    }

    public void addPatient(Patient2 p){
        patients.add(p);
    }

}


//------------- TECHNICAL EXAMPLE ---------------
class PaymentGateway{
    public void processPayment(double amount){
        System.out.println("payment done of amount : " + amount);
    }

}

class PaymentService{

    public void makePayment (PaymentGateway gateway, double amount){
        gateway.processPayment(amount);
    }

}
