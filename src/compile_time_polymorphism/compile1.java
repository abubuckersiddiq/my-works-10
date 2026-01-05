package compile_time_polymorphism;

public class compile1 {
																//method overloading
	public static void main(String[] args) {
		System.out.println("hello");
		main(10);
		main(15, "Siddiq");
		main(22, 25,30);
	}
	
	public static void main(int a) {
		System.out.println("one formal arguments");
	}
	
	public static void main(int a , String ab) {
		System.out.println("two formal arguments");
	}
	
	public static void main(int a, int b1, int c) {
		System.out.println("three formal arguments");
	}

}
