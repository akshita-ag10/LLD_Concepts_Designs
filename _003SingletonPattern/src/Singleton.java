//will see it in more detail after learning multi-threading

public class Singleton {
    public static void main(String[] args) {

    }
}

class Logger{
    private static Logger logger;

    //constructor is made private
    private Logger(){
    }

    //why getInstance method is static? b/c if it is non static -
    // to call this method, you need an object of Logger.
    // But the constructor is private, so you cannot create that object.

    //added synchronized keyword, to make it thread safe
    //if it is not synchronized, 2 threads might find logger == null and create separate instances.
    public static synchronized Logger getLoggerInstance(){
        if(logger==null){
            logger = new Logger();
        }
        return logger;
    }

    /*
    Other implementations to understand
    Implementation	            Lazy?	    Thread-safe?
    Basic Singleton	            Yes	        No
    Synchronized method	        Yes	        Yes
    Double-checked locking	    Yes	        Yes (with volatile)
    Bill Pugh	                Yes	        Yes
    Enum Singleton	            No      	Yes
    (Enum Singleton is not lazy- it is initialized when enum class is initialized)
    */
}


