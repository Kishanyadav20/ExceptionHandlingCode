package exceptionHandling;
// here the classCastException Arrise
public class Program4 {
	public static void main(String[] args) {
		Object x ="Mohan";
		String s=(String) x;
		System.out.println(s.length());
		
		System.out.println(((String)x).length());
		
		System.out.println((Integer)x);
	}

}
