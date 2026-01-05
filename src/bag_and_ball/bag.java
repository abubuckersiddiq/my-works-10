package bag_and_ball;

public class bag {
	ball ref;
	 
	public void addProduct(ball ref) {
		if( isBagEmpty()) {
			this.ref = ref;
			System.out.println("Ball is Added to the Bag");
		}
		
		else
		{
			System.out.println("Bag is already filled");
		}
		
	}
	
	public void removeProduct() {
		if(!isBagEmpty())
		{
			ref = null;
			System.out.println("bag is being empty");
		}
		else {
			System.out.println("bag is already empty");
		}	
	}
	
	public void showGame() {
		if(isBagEmpty()) {
			System.out.println("it is already empty.. ntg to show");
		}
		else
		{
			if(ref instanceof basket_ball)
			{
				basket_ball bb = (basket_ball) ref; // downcasting
				bb.basketball();
				bb.displayradius();
			}
			else if ( ref instanceof tennis_ball) {
				tennis_ball tb = (tennis_ball) ref; //downcasting
				tb.tennisball();
				tb.displayradius();
			}
		}
//		ball bb = new basket_ball(30);
//		ball tb = new tennis_ball(10);
//		if (ref.radius > 10)
//		{
//			basket_ball bb1 = (basket_ball) bb;
//			bb1.basketball();
//		}
//		else if (ref.radius <= 10)
//		{
//			tennis_ball tb1 = (tennis_ball) tb;
//			tb1.tennisball(); 
		//}
		

	}
	
	
	
	public boolean isBagEmpty() {
	return ref == null? true : false;
	}

}
