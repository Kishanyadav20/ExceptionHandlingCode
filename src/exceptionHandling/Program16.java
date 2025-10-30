package exceptionHandling;

public class Program16 {
public static void main(String[] args) {
	try {
		System.out.println(10/0);
	} finally {
	System.out.println("finally block");
	System.out.println("mohan".charAt(8));
	}
}
}
