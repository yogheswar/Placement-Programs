package oops;
class Animal{
	void eating() {
		System.out.println("veggies");
	}
}

class Bear extends Animal{
	void eating() {
		System.out.println("spinach");
	}
}
class panda extends Animal{
	void eating() {
		System.out.println("bamboo");
	}
}
public class Polymorphism_overriding {

	public static void main(String[] args) {
		Animal obj;
		obj=new Bear();
		obj.eating();
		obj=new panda();
		obj.eating();

	}

}
