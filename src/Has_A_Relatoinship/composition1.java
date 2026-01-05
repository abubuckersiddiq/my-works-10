package Has_A_Relatoinship;

public class composition1 {
	String Car_Name;
	double price;
	String brand;
	composition engine;
	
	//constructor
	public composition1(String Car_Name, double price , String brand , composition engine)
	{
		this.Car_Name = Car_Name;
		this.price = price;
		this.brand = brand;
		this.engine = engine;
		
	}
	
	
	
	
	//getter method;
	public String getname() {
	return Car_Name;
	}
	
	public double getprice() {
		return price;
	}
	public String getbrand() {
		return brand;
		
	}
	public composition getengine() {
		return engine;
	}
	
	//details
	public void details() {
		System.out.println("Car Name :"+ Car_Name);
		System.out.println("price :"+ price );
		System.out.println("brand:" + brand);
	}
	

}
