package encapsulation;
import java.util.*;
public class aadhar_factory {
	static Scanner sidd = new Scanner (System.in);
		public static void main(String[] args) {
			
			aadharcard  c1 = new aadharcard ("july", "24-03-2003", 123456, "thanjavur",  123456789 ) ;
			aadharcard  c2 = new aadharcard ("siddiq", "29-07-2003", 16544, "chennai",  123456789 ) ;
			aadharcard  c3 = new aadharcard ("jackie chan", "01-01-2001", 123456, "japan",  123456789 ) ;
			aadharcard  c4 = new aadharcard ("uncle", "2-07-2006", 123456, "vishagapattinam",  123456789 ) ;
			aadharcard  c5 = new aadharcard ("gilbert times", "24-03-2000", 123456, "chengalpattu",  123456789 ) ;
			
			
			aadharcard [] c = {c1,c2,c3,c4,c5};
			boolean flag = true;
			do {
				System.out.println("\t\t\t welcome to aadharcard portal");
				System.out.println("\t\t\t take by goverment of India");
				System.out.println("1. get User ");
				System.out.println("2. set User");
				System.out.println("3.Exit");
				System.out.print("Enter a Number:");    
				int choice  = sidd.nextInt();
				
				switch (choice) {
																		//GETTING ALL THE DETAILS
				case 1 :
					for(int i = 0 ; i<c.length; i++)
					{
						System.out.println((i+1)+". "+c[i].getname());
						
					}
					System.out.println("6.Exit");
					System.out.print("whom detials you want to see: ");
					int choice1 = sidd.nextInt();
					boolean firstflag = true;
					do {
						switch (choice1)
						{
						case 1 : 
							display(c,choice1);           
							firstflag = false;
							break;
							
						case 2: 
							display(c,choice1);
							firstflag = false;
							break;
							
							
						case 3: 
							display(c,choice1);
							firstflag = false;
							break;
							
							
						case 4 :
							display(c,choice1);
							firstflag = false;
							break;
							
						case 5 :
							display(c,choice1);
							firstflag = false;
							break;
							
						case 6:
							System.out.println("main menu");
							firstflag = false;
							break;
							
							
							
						default:
							System.out.println("your pick is wrong try! try again!!");
						
						}
					}
					while( firstflag);
				
					
					break;
				case 2: 
																				/// SETTING ALL THE DETIALS
					boolean setflag = true;
					do {
						System.out.println("\t\t\t WELCOME TO THE MODIFICATION SECTOIN");
						for(int i = 0 ; i<c.length; i++)
						{
							System.out.println((i+1)+". "+c[i].getname());
							
						}
						System.out.println("6. Exit");
						System.out.println("whom you want to modify:");
						int setchoice = sidd.nextInt();
						switch(setchoice)
						{
						case 1:
							System.out.println("which section you want to modify");
							setdisplay(c,setchoice);
							setflag = false;
							break;
							
						case 2:
							System.out.println("which section you want to modify");
							setdisplay(c,setchoice);
							setflag = false;
							
							break;
							
						case 3:
							System.out.println("which section you want to modify");
							setdisplay(c,setchoice);
							setflag = false;
							break;
						case 4: 
							System.out.println("which section you want to modify");
							setdisplay(c,setchoice);
							setflag = false;
							break;
							
							
						case 5:
							System.out.println("which section you want to modify");
							setdisplay(c,setchoice);
							setflag = false;
							break;
							
						case 6:
							System.out.println("Redirecting back to main page");
							setflag = false;
							break;
							
							
							
						default :
							System.out.println("invalid input");
							 
							
							
							
						}
					}
					while(setflag);
					
				
		
					
					break;
					
				case 3:
					System.out.println("thank YOU");
					flag = false;
					break;
				
				default: 
					System.out.println("invalid picking.. try again");
					
					
				}
			}
			while (flag);
			
			
			
			
		}
		public static void display( aadharcard c[] , int choice1) {
			boolean flag = true;
			do {

				
		
				System.out.println("1.DOB");
				System.out.println("2.aadharno");
				System.out.println("3.address");
				System.out.println("4.contact");
				System.out.println("5.Exit");
				System.out.print("your choice: ");
				int cho = sidd.nextInt();
				switch(cho)
				{
				case 1:
					System.out.println( c[choice1-1].getDOB());
				
					break;
				
				case 2:
				
					System.out.println( c[choice1-1].getaadharno());
				
					break;
					
				case 3:
					System.out.println(c[choice1-1].getaddress());
				
					break;
					
				case 4:
					
					System.out.println(c[choice1-1].getcontact());
					break;
					
				case 5: 
					System.out.println("thanks for visiting");
					flag = false;
					break;
					
				default:
					System.out.println("invalid Input");
					break;
					
				}
			}
			while (flag) ;
			
			
		
		}
		
		
												//SETTER
		public static void setdisplay(aadharcard []c, int setchoice)
		{
			boolean flag = true;
			do {

				
		
				System.out.println("1.DOB");
				System.out.println("2.aadharno");
				System.out.println("3.address");
				System.out.println("4.contact");
				System.out.println("5.Exit");
				System.out.print("your choice: ");
				int cho = sidd.nextInt();
				sidd.nextLine();
				
				switch(cho)
				{
				case 1:
					System.out.print("enter the value to modfiy: ");
					String dob = sidd.nextLine();
					c[setchoice -1 ].setDOB(dob);
					
				
					break;
				
				case 2:
				
					System.out.print("AadharNo modification is not Possible! ");
					System.out.println();
//					int aadharno = sidd.nextInt();
//					c[setchoice -1 ].setaadharno(aadharno);
				
					break;
					
				case 3:
					System.out.print("enter the value to modfiy: ");
					String add = sidd.nextLine();
					c[setchoice -1 ].setaddress(add);
				
					break;
					
				case 4:
					
					System.out.print("enter the value to modfiy: ");
					long con= sidd.nextLong();
					c[setchoice -1 ].setcontact(con);
					break;
					
				case 5: 
					System.out.println("thanks for visiting");
					flag = false;
					break;
					
				default:
					System.out.println("invalid Input");
					break;
					
				}
			}
			while (flag) ;
			
		}

	}


