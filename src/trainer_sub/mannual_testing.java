package trainer_sub;

public class mannual_testing extends sub{
	String sub = "manual Testing";
	//sub trainer;
	mannual_testing(String trainer){
		super(trainer);
	}
	
	public void learning() {
		System.out.println("the trainer is teaching "+sub+" subject");
		System.out.println(" the trainer is:" +trainer);
	}

}
