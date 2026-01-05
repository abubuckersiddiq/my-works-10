package interface1;

public interface interface2 {
public void display();
}

abstract class print{
	public abstract void print();
}


class print1 extends print implements interface2{
	public void display() {
		System.out.println("displaying");
	}
	public void print() {
		System.out.println("printing");
	}
	
	public static void main(String[] args) {
		interface2 inter = new print1();
		inter.display();
		print1 down = (print1) inter;
		down.print();
	}
	
}
