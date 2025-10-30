package exceptionHandling;

import java.util.Scanner;

public class Program6 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st number: ");
		int a = sc.nextInt();
		
		System.out.println("Enter your 2nd number:");
		int b= sc.nextInt();
		
		System.out.println(a+"+"+b+"="+(a+b));
		System.out.println(a+"-"+b+"="+(a-b));
		
		try {
			System.out.println("Try block start");
			System.out.println(a+"/"+b+"="+(a/b));
			System.out.println("Try block ends ");
		}catch(ArithmeticException e) {
			System.out.println("=======");
			System.out.println(e);
			System.out.println(e.getMessage());
			System.out.println(e.getStackTrace());
			System.out.println(a+"/"+b+"= Infinity");
			System.out.println(a*b);
		}
	}

}
