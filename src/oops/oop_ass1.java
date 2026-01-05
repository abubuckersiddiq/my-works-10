package oops;
import java.util.*;
public class oop_ass1 {
	
		int SNO;
		String name;
		int quantity;
		double price;
		//constructor creation
		oop_ass1(int SNO ,String name, int quantity, double price)
		{
			this.SNO = SNO;
			this.name = name; 
			this.quantity = quantity;
			this.price = price;
		}
		
		public void details()
		{
			System.out.print(SNO);
			System.out.print( "\t\t\t"+name);
			System.out.print( "\t\t\t"+quantity);
			System.out.print("\t\t\t\t"+ price);
			
		}	
	}

	 class shop{
		 static Scanner sidd = new Scanner(System.in);
		 public static void main(String[] args) {
			 double calc = 1;
			 System.out.println("\t\t\t\t\tBILL GENERATION");
			System.out.println("SNO: \t\t\t Name: \t\t\t Quantity: \t\t\t  price:\t\t\t total");
			oop_ass1 f1 = new oop_ass1(1, "orange" , 1, 100);
			oop_ass1 f2 = new oop_ass1(2 , "apple" , 2, 200);
			oop_ass1 f3 = new oop_ass1(3 , "melon" , 2, 150);
			oop_ass1 f4 = new oop_ass1 (4 , "durain" , 5,500);
			oop_ass1 [] fruits = {f1,f2,f3,f4};
			for(int i = 0; i < fruits.length; i++)
			{
				calc  = fruits[i].quantity * fruits[i].price; 
				fruits[i].details();
				System.out.print("\t\t\t"+calc);
				System.out.println();
				calc = 1;
			}
			
		}
		
	}

