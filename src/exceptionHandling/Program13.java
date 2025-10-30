package exceptionHandling;

import java.io.FileNotFoundException;

public class Program13 {
	public static void main(String[] args) {
		//System.out.println(10/0);
		//throw new ArithmeticException();
		try {
		throw new FileNotFoundException();
	}catch(Exception e) {
		System.out.println(e.getMessage());
		
	}
		//throw new InterruptedException();
       for(int i=1; i<=10; i++) {
    	   System.out.println(i);
       }
       
       try {
		Thread.sleep(600);
	} catch (InterruptedException e) {

		System.out.println(e.getMessage());
	}
}
}
