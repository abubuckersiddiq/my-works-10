package trainer_sub;

public class web extends sub {
	String sub = "Web Technology";
	//sub trainer;
	web(String trainer)
	{
		super(trainer);
	}
	
	public void learning() {
		System.out.println("trainer teaches "+sub+" subject");
		System.out.println(" the trainer is:" +trainer);
	}

}
