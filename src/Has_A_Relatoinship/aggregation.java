package Has_A_Relatoinship;

public class aggregation {
	
													///what is aggregation 
													///without the need of creating one object we can easily create another one is called aggregation 
													///mobile example
													//Sim Name:
	String name;
	String type;
	private double plan_price;
	boolean sim_inserted;
	//public int price;
	
	//constructor
	public aggregation( String name, String type , double plan_price, boolean sim_inserted){
		this.name = name;
		this.type = type;
		this.plan_price = plan_price;
		this.sim_inserted = sim_inserted;
	}
	
	
	//getter method
	public String getname() {
		return name;
		
	}
	public String gettype() {
		return type;
		
	}
	public double getplan_price() {
		return plan_price;
		
	}
	public boolean getinserted() {
		return sim_inserted;
	}
	
	
//	//setter method
	public void setname(String name)
	{
		this.name = name;		
	}
	public void settype( String type)
	{
		this.type = type;		
	}
	public void setprice(double plan_price)
	{
		this.plan_price = plan_price;
	}
	public void setsim_inserted(boolean sim_inserted) {
		this.sim_inserted = sim_inserted;
	}
	
	
	
	public void sim_detials() {
		System.out.println("name of the sim :" + name);
		System.out.println("type of the sim :" +type);
		System.out.println("price for the plan :" + plan_price);
		System.out.println("is sim inserted :" +sim_inserted);
	}
	
	
	
	
												

}
