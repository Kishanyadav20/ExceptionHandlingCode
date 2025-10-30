package exceptionHandling;

import java.util.Scanner;

public class Program9 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
	
		System.out.println("Enter the first number");
		int a = sc.nextInt();
		
		System.out.println("Enter the second number");
		int b= sc.nextInt();
		
		for(int i=1;i>b; i++) {
			System.out.println(i);
		}
		System.out.println(a+b);
		System.out.println(a-b);
		try {
			System.out.println(a+"/"+b+"="+a/b);
		}catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		finally {
			
			System.out.println("finally starts");
			sc.close();
			System.gc();
		}
		
	}

}
