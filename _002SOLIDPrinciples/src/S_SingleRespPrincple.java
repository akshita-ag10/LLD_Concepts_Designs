/*Single Responsibility Principle says:
A class should have only one reason to change.
One class = one responsibility.
*/

public class S_SingleRespPrincple {

}

//-------- WITHOUT S ------------
class User{
    private String name;
    private String email;

    public void saveToDb(){
        System.out.println("saving to db user :" + this.name);
    }

    public void printUser(){
         //printing logic
    }

    public void sendWelcomeEmail(){
        //welcome email logic
    }
}

//-------- WITH S ---------------
class User2{
    private String name;
    private String email;
}

class UserRepository{
    public void saveToDb(User2 user){
        //saving logic
    }
}

class UserPrinter{
    public void printUser(User2 user){
        //printing logic
    }
}

class EmailService{
    public void sendWelcomeEmail(User2 user){
        //welcome email logic
    }
}
