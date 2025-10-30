package exceptionHandling;

public class Program5 {
	public static void main(String[] args) {
		String s1 = "3a06";
		System.out.println(s1+100);
		System.out.println(s1);
		Integer x= Integer.parseInt(s1);//here is the numberFormatException arrise
		System.out.println(x+100);
	}

}
