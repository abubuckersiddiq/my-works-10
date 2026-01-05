package Has_A_Relatoinship;
import java.util.*;
public class aggregation2 {
	static Scanner sidd = new Scanner(System.in);
	public static void main(String[] args) throws InterruptedException {
		
												//OBJECT CREATION FOR SIM
		aggregation sim = new aggregation("NULL" , "NULL" , 0.00 , false );
		
												//OBJECT CREATION FOR MOBILE
		aggregation1 mobile = new aggregation1 ("NEO 9 pro" , "8 Gen2", 32000);
		boolean flag = true;
		
		do {
			System.out.println("\t\t\t welcome to the mobile market");
			System.out.println("1. Mobile SPEC");
			System.out.println("2.SIM SPEC");
			System.out.println("3.Add sim");
			System.out.println("4.remove");
			System.out.print("enter a choice");
			int choice = sidd.nextInt();
			switch(choice)
			{
			case 1:
				
				System.out.println("\t\t\tdisplaying the specification of mobile");
				mobile.detials();
				//flag = false;
				break;//mobile spec;
				
				
			case 2:
				
				System.out.println("\t\t\tdisplaying the specification of mobile");
				sim.sim_detials();
				break;//sim spec;
				
				
				
			case 3:
				System.out.println("wanted to insert a sim");
				if(isempty(sim.sim_inserted))
				{
				
					System.out.println("sim installation initiated");
					
					System.out.println("what sim you want to insert:");
					System.out.println("1. Airtel");
					System.out.println("2. JIO");
					int choice1 = sidd.nextInt();
					switch(choice1)
					{
					case 1: 
						sim.setname("Airtel");
						boolean network = true;
						do {
							System.out.println("which type you prefer :");
							System.out.println("1.5G");
							System.out.println("2.4G");
							System.out.println("3. Return");
							int choice2 = sidd.nextInt();
							switch(choice2)
							{
							case 1: 
								sim.setsim_inserted(true);
								sim.settype("5G");
								sim.setprice(600);
								network = false;
								break;
								
							case 2 :
								sim.setsim_inserted(true);
								sim.settype("4G");
								sim.setprice(300);
								network = false;
								break;
								
							case 3:
								network = false;
								break;
								
							default:
								System.out.println("Invalid! Try Again");
			
								
							}
							
						}//second do while();
						while(network);
						break; //Airtel
						
						
						
					case 2: 
						sim.setname("JO");
						boolean network1 = true;
						do {
							System.out.println("which type you prefer :");
							System.out.println("1.5G");
							System.out.println("2.4G");
							System.out.println("3. Return");
							int choice2 = sidd.nextInt();
							switch(choice2)
							{
							case 1: 
								sim.setsim_inserted(true);
								sim.settype("5G");
								sim.setprice(600);
								network1 = false;
								break;
								
							case 2 :
								sim.setsim_inserted(true);
								sim.settype("4G");
								sim.setprice(300);
								network1 = false;
								break;
								
							case 3:
								network1 = false;
								break;
								
							default:
								System.out.println("Invalid! Try Again");
			
								
							}
							
						}//third do while();
						while(network1);
						break;//JIO
								
				}
				
			}
				
			break;//add sim;	
			case 4:
				//remove sim
				
				
				if(sim.getname() != "NULL")
				{
					System.out.println("Removing Section");
					sim.setname("NULL");
					sim.settype("NULL");
					sim.setprice(0.00);
					System.out.println("removd successfully");
				}
				else {
					System.out.println("Nothing To Remove");
				}
				
				
				
				
			
				
				
		}// first swtich
			
			
			
			
		}// first do while();
		while(flag);
		
		
		
	}
	
	public static  boolean isempty(boolean sim_inserted) {
		if(sim_inserted == false)
			
		{
			return true;
		}
		return false;
	}
	
}

