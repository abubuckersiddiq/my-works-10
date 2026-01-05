package animal_zoo;

public class panther extends animal {
	String name = "panther";
	int age = 25;
	
	panther(){
		super("panther", 25);
	}
	@Override
	public void animalSound() {
		System.out.println("the panther  Grunts");
		System.out.println("animal :"+ name);
		System.out.println("age:"+ age);
	}
}

