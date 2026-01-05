package animal_zoo;
import java.util.*;
public class user_interface {
	static Scanner sidd = new Scanner(System.in);
	public static void main(String[] args) {
		zoo zoo = new zoo();
		
		
		boolean flag = true;
		do {
			System.out.println("1.add animal");
			System.out.println("2.remove animal");
			System.out.println("3.check the zoo");
			System.out.println("4.show the animal sound");
			System.out.println("5.exit");
			int choice = sidd.nextInt();
			switch(choice)
			{
				case 1 :
					System.out.println("which animal to add:");
					System.out.println("1.lion");
					System.out.println("2.elephant");
					System.out.println("3.panther");
					System.out.print("enter your choice");
					int choice1 = sidd.nextInt();
					switch(choice1)
					{
						case 1:
							zoo.addanimal(new lion());
							break;
							
						case 2:
							zoo.addanimal(new elephant());
							break;
							
						case 3:
							zoo.addanimal(new panther());
							break;
							
						default:
							System.out.println("invalid input");
							
							
					}
					//flag = false;
					break;
					
				case 2:
					zoo.removeanimal();
					break;
					
				case 3:
					if(zoo.isZooEmpty())
					{
						System.out.println("it is empty");
						break;
					}
					else {
						System.out.println("it has an animal");
						break;
					}
					
					
				case 4 :
					zoo.itsounds();
					break;
					
				case 5:
					flag = false;
					System.out.println("thank you");
					break;
					
				default:
					System.out.println("invalid input");
					
			}
		}
		while(flag);
		
		
	}
}
