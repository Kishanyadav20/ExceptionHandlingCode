package exceptionHandling;

import java.util.Scanner;

public class Program8 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
			System.out.println("Enter the 1st Number: ");
			int a=sc.nextInt();
			System.out.println("Enter the 2nd Number: ");
			int b=sc.nextInt();
			System.out.println(a+"+"+b+"= "+(a+b));
			System.out.println(a+"-"+b+"= "+(a-b));
			try {
				System.out.println(a+"/"+b+"= "+(a/b));
			}catch(Exception e) {
				System.out.println(e);
				System.out.println(e.getMessage());
			}
			System.out.println(a+"*"+b+"= "+(a*b));
		}catch(Exception e) {
			
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("Finally starts");
			sc.close();
			//fw.close();
			System.gc();
			System.out.println("Finally Ends");
		}
		System.out.println("=====Program Ends======");
	}
}