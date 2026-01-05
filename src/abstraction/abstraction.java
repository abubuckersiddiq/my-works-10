package abstraction;

public abstract class abstraction {
	//the percentage of abstraction will reduce if any implementation in abstract class is given 
	//for eg:
	public abstract void login();
	public abstract void startCourse();
	public void attendence()
	{
		System.out.println("attendence is taken");
	}
}


class abs30 extends abstraction{
	@Override
	public void login() {
		System.out.println("login session completed");
	}
	
	@Override
	public void startCourse() {
		System.out.println("the Course is gonna Start");
	}
	
	public static void main(String[] args) {
		abstraction abs = new abs30();
		abs.login();
		abs.startCourse();
		abs.attendence();
	}
}
