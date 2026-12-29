package oops;
class Admin{
	Admin(){
		System.out.println("Admin displayed");
	}
}
class Employees extends Admin{
	Employees(){
		// super() default super keyword
		System.out.println("Employee is displayed");
	}
	Employees(int a){
		System.out.println(a);
	}
}
class Salary extends Employees{
	Salary(){
		super(15000);
		System.out.println("Salary is displayed");
	}
}
public class Superkey {
	public static void main(String[] args) {
		Salary s=new Salary();
		Employees e=new Employees();
	}
}