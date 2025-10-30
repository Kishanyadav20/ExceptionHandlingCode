package exceptionHandling;

public class Register {
public static void checkEligibility (int age) throws UnderAgeException {
	if(age>18) {
		System.out.println("you are eligible for registartion");
		
	}else {
		throw new UnderAgeException("you are only" +age+"years so not eligible");
	}
}
}
