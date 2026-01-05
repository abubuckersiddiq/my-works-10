package animal_zoo;

public class animal {
	private String name;
	private int age;
	
	animal(String name, int age){
		this.name = name;
		this.age = age;
	}
	
	
	//getters
	public String getname() {
		return name;
	}
	public int  getage() {
		return age;
	}
	
	//setters
	public void setname(String name) {
		this.name = name;
	}
	
	
	public void setage(int age)
	{
		this.age = age;
	}
	
	//overriding
	public  void animalSound() {
		System.out.println("it makes a sound");
	}

}
