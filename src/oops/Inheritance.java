package oops;
class Animals{
	void eat() {
		System.out.print("pedegree");
	}
}
class Bark extends Animals{
	void bark() {
		System.out.println("Dog is barking");
	}
}
class Dog extends Bark{
	void dog() {
		System.out.println("Dog is a pet animal");
	}
}
public class Inheritance {
	public static void main(String[] args) {
		Dog dog=new Dog();
		dog.dog();
		dog.bark();
		dog.eat();
	}

}
