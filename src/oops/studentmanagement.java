package oops;
interface TeamLead{
	void announcement();
}
interface Manager{
	void managing();
}
class Employee implements TeamLead,Manager{
	void employee() {
		System.out.println("Employee displayed");
	}
	public void announcement() {
		System.out.println("Tl displayed");
	}
	public void managing() {
		System.out.println("Manager displayed");
	}
}
class Intern extends Employee{
	void working() {
		System.out.println("Intern displayed");
	}
}
class Stud extends Employee{
	void stud() {
		System.out.println("Student displayed");
	}
}
class child extends Stud{
	void children() {
		System.out.println("Child displayed");
	}
}
class Parent extends child{
	void parent() {
		System.out.println("Parent displayed");
	}
}
public class studentmanagement {
	public static void main(String[] args) {
		Parent parent=new Parent();
		Intern intern=new Intern();
		parent.parent();
		parent.children();
		parent.stud();
		intern.working();
		intern.employee();
		intern.announcement();
		intern.managing();
	}

}
