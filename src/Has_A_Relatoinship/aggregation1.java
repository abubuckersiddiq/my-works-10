package Has_A_Relatoinship;

public class aggregation1 {
	//mobile
	private String name ;
	private String SOC;
	private double price;
	//constructor 
	aggregation1(String name, String SOC, double price)
	{
		this.name = name;
		this.SOC = SOC;
		this.price = price;
	}
	
	//getter method
	public String getname() {
		return name;
	}
	public String getSOC() {
		return SOC;
	}
	public double getprice() {
		return price;
	}
	
	public void detials() {
		System.out.println("name of the mobile:"+name);
		System.out.println("SOC of the mobile:" + SOC);
		System.out.println("price of the mobile :"+ price);
	}

	
}
