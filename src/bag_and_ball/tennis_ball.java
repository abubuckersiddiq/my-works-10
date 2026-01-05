package bag_and_ball;

public class tennis_ball extends ball{
	String game = "tennis ball";
	tennis_ball(int radius){
		super(radius);
	}
	
	public void tennisball() {
		System.out.println("the game can be played is:" + game);
	}
}
