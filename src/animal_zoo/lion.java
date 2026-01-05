package animal_zoo;

public class lion extends animal{

	String name = "lion";
	int age = 20;
	
	lion(){
		super("lion",20);
	}
	@Override
	public void animalSound() {
		System.out.println("the lion roars ");
		System.out.println("animal :"+ name);
		System.out.println("age:"+ age);
	}
}
