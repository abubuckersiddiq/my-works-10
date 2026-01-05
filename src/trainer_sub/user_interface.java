package trainer_sub;
import java.util.*;
public class user_interface {
	static Scanner sidd= new Scanner(System.in);
	public static void main(String[] args) {
		boolean flag = true;
		do {
			System.out.println("1.java");
			System.out.println("2.web tech");
			System.out.println("3.Mannual Testing");
			System.out.println(" 4. Exit");
			System.out.print("enter a choice");
			int choice = sidd.nextInt();
			switch(choice) {
				case 1:
					sub java = new java("Tabrez");
					java tab = (java) java;
					tab.learning();
					break;
					
				case 2:
					sub web = new web("pranav");
					web pra = (web) web;
					pra.learning();
					break;
					
				case 3:
					sub mt = new mannual_testing("dhoni");
					mannual_testing dho = (mannual_testing) mt;
					dho.learning();
					break;
					
					
				case 4:
					flag = false;
					break;
					
					
					
				default :
					System.out.println("invalid input");
					
					
			}
		}
		while(flag);
		
	}
}
