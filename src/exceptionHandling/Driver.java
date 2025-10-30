package exceptionHandling;

import java.util.Scanner;

public class Driver {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age");
        int age = sc.nextInt();
        try {
			Register.checkEligibility(age);
		} catch (UnderAgeException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
        finally {
			sc.close();
		}
	}

}
