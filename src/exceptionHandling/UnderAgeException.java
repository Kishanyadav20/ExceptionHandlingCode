package exceptionHandling;

public class UnderAgeException extends Exception {
     UnderAgeException(){
    	 
     }
     
     UnderAgeException(String message){
    	 super(message);
     }
}
