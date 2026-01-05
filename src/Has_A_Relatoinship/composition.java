package Has_A_Relatoinship;

												///COMPOSITION:
												///WITHOUT ONE METHOD WE CANT ABLE TO CREATE ANOTHER METHOD 

 																//ENGINE SPEC
public class composition {
	private String CC;
	private long chasisNO ;
	private String cooling;
	
	//constructor
	public composition(String CC, int chasisNO , String cooling)
	{
		this.CC = CC;
		this.chasisNO = chasisNO;
		this.cooling = cooling;
		
	}
	
	//getter method 
	public String getCC() {
		return CC;
	}
	public long getNO() {
		return chasisNO;
	}
	public String getcooling(){
		return cooling;
	}
	
	public void details() {
		System.out.println("\t\t\t ENGINE SPEC");
		System.out.println("CC:" + CC);
		System.out.println("Chasis NO:" + chasisNO);
		System.out.println("cooling:" + cooling);
		
	}

}
