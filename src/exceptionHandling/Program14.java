package exceptionHandling;

public class Program14 {
public static void main(String[] args) {
	System.out.println("MAin starts");
	test();
	System.out.println("Main ends ");
}

public static void test() {
	throw new ArithmeticException();
}
}
