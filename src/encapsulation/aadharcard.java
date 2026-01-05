package encapsulation;
import java.util.*;
public class aadharcard {
	
	
		static Scanner sidd = new Scanner(System.in);
		String name;
		String DOB;
		private final int aadharno;
		String address;
		long contact;
		
		//constructor
		aadharcard(String name, String DOB, int aadharno, String address, long contact)
		{
			
			this.name = name;
			this.DOB = DOB;
			this.aadharno = aadharno;
			this.address = address;
			this.contact = contact;
			
		}
		
		
		//getter method 
		public String getname()
		{
			return name;
		}
		
		public String getDOB()
		{
			if(verify())
			{
				return DOB;
					
			}
			System.out.println("verification failed");
			return "";
		}
		public int getaadharno()
		{
			if(verify())
			{
				return aadharno;
					
			}
			System.out.println("verification failed");
			return -1;
		}
		public String getaddress()
		{
			if(verify())
			{
				return address;		
			}
			System.out.println("verification failed");
			return "";
		}
		public long  getcontact()
		{
			if(verify())
			{
				return contact;
					
			}
			System.out.println("verification failed");
			return -1;
		}
		
		
		//setter method
		
		public void setname(String name)
		{
			if(verify()) {
				this.name = name;
				System.out.println("verification successful");
			}
			else
				System.out.println("verification falied"); 
		}
		public void setDOB(String DOB)
		{
			if(verify()) {
				this.DOB = DOB;
				System.out.println("verification successful");
			}
			else
				System.out.println("verification falied");
		}
//		public void setaadharno(int aadharno)
//		{
//			if(verify()) {
//				this.aadharno = aadharno;
//				System.out.println("verification successful");
//			}
//			else
//				System.out.println("verification falied");
//		}
		public void setaddress(String address)
		{
			if(verify()) {
				this.address = address;
				System.out.println("verification successfully");
			}
			else
				System.out.println("verification falied");
		}
		public void setcontact(long contact)
		{
			if(verify()) {
				this.contact = contact;
				System.out.println("verification successfully");
			}
			else
				System.out.println("verification falied");
		}
		
		
		public boolean verify() {
			System.out.print("enter your contact number:");
			int con = sidd.nextInt();
			if(contact == con)
			{
				int otp = (int) (Math.random()*9000+1000);
				System.out.println("otp:" + otp);
				System.out.print("enter your otp:");
				int otp1 = sidd.nextInt();
				if(otp == otp1)
				{
					return true;
				}		
			}
			return false;
			
		}

		
		

	}



