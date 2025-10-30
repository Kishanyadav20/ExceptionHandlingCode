package exceptionHandling;

import java.io.FileNotFoundException;

public class Program15 {
public static void main(String[] args) {
	System.out.println("Main Starts");
	try {
		test();
	} catch (FileNotFoundException e) {
		System.out.println(e.getMessage());
		System.out.println("Main ends ");
	}
}
public static void test() throws FileNotFoundException {
	throw new FileNotFoundException("File not found");
}
}
