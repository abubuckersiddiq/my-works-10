package bag_and_ball;

public class ball {
	int radius;
	ball(int radius){
		this.radius = radius;
	}
	
	//getter method
	
	public int getradius() {
		return radius;
	}
	
	public void setradius(int radius)
	{
		this.radius = radius;
	}
	
	
	public void displayradius() {
		System.out.println("the radius of the ball is:"+ radius);
	}

}
