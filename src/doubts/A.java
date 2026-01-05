package doubts;

public class A {
	public void  a() {
		System.out.println("hello from class A");
	}

}

class B extends A {
	public void b() {
		System.out.println("hello from class B");
	}
		

}

class C extends B{
	public void c() {
		System.out.println("hello from class C");
	}
}

class D extends C{
	public void d() {
		System.out.println("hello from class D");
	}
	
}

class E{
	public static void main(String[] args) {
		D d = new D();
		d.a();
		d.b();
		d.c();
		d.d();
		
		
	}
}
