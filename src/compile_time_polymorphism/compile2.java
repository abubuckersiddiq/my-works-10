package compile_time_polymorphism;

public class compile2 {
															//CONSTRUCTOR OVERLOADING
	compile2(){
		System.out.println("no argument");
	}
	
	
	compile2(int a)
	{
		System.out.println("one arg");
	}
	
	compile2(int a , String aa)
	{
		System.out.println("two arg");
	}
	
	
	compile2(int a , int b , int c )
	{
		System.out.println("three arg");
	}
	
	public static void main(String[] args) {
		compile2 com = new compile2();
		compile2 com1 = new compile2(21);
		compile2 com2 = new compile2(22, "siddiq");
		compile2 com3Compile2 = new compile2(1,2,4);
		
		
		
	}
	
	
	

	}


