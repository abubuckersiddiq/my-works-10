package animal_zoo;

public class elephant extends animal{
	String name = "elephant";
	int age = 22;
	
	elephant(){
		super("elephant" , 22);
	}
	@Override
	public void animalSound() {
		System.out.println("the elephant trumpet ");
		System.out.println("animal :"+ name);
		System.out.println("age:"+ age);
	}

}
