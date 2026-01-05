package Has_A_Relatoinship;

public class composition2 {
	public static void main(String[] args) {
		//object creation for composition
		composition engine1 = new composition("1500" ,123456789 ,"liquid cooled" );
		
		
		//object creation for compositon1
		composition1  C1= new composition1("Rover" , 1000000 , "Land Rover" , engine1);
		C1.details();
		engine1.details();
		
	}

}
