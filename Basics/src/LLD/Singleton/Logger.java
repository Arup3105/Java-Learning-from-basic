package LLD.Singleton;

public class Logger {
    private static Logger instance;

    private  Logger(){
        System.out.println("Logger initialized");
    }
    public static Logger getInstance(){
        if(instance == null){
            instance = new Logger();
        }
        return instance;
    }
    public void log(String message){
        System.out.println("[Log] : "+message);
    }
}

//class Main{
//    public static void main(String[] args){
//        Logger l1 = Logger.getInstance();
//        Logger l2 = Logger.getInstance();
//        Logger l3 = Logger.getInstance();
//
//        l1.log("App started");
//        l2.log("User logged in");
//        l3.log("Payment processed");
//
//        System.out.println(l1 == l2);
//        System.out.println(l2 == l3);
//    }
//}
