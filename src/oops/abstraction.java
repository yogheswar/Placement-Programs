package oops;
class User{
	String name="Yoghes";
	void display() {
		System.out.println("Steps to switch on the display");
	}
}
class Projector extends User{
	String name="Bala";
	void display() {
		System.out.println("Internal implementation is hidden");
		System.out.println(name);
		System.out.println(super.name);
		super.display();
	}
}
public class abstraction {

	public static void main(String[] args) {
		Projector obj=new Projector();
		obj.display();

	}

}
