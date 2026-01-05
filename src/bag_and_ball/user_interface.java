package bag_and_ball;
import java.util.*;
public class user_interface {
	static Scanner sidd = new Scanner (System.in);
	public static void main(String[] args) {
		bag obj = new bag();
		boolean flag = true;
		do {
			System.out.println("welcome to th game");
			System.out.println("1.add BALL \n 2.Remove BALL 3.Bag Is Empty  \n 4.Game can be played  \n 5.Exit");
			int choice = sidd.nextInt();
			switch(choice)
			{
				case 1:
					System.out.println("which ball you need to add");
					System.out.println("1.basket Ball \n 2.Tennis Ball");
					int choice1 = sidd.nextInt();
					switch(choice)
					{
						case 1:
							obj.addProduct(new basket_ball (30));
							break;
							
							
						case 2:
							obj.addProduct(new tennis_ball(10));
							break;
					}
					break;
					
				case 2:
					obj.removeProduct();
					break;
					
				case 3:
					if(obj.isBagEmpty())
						{
						System.out.println(true);
						}
					else {
						System.out.println(false);
					}
					break;
					
				case 4 :
					obj.showGame();
					break;
					
				case 5:
					flag = false;
					break;
					
				default:
					System.out.println("invalid input");
			}
			
			
		}
		while (flag);
		
		
	}
	
	
}
