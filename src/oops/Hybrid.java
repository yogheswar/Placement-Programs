package oops;
interface Theorys{
	void assignment();
}
interface Labs{
	void practical();
}
class Sems{
	void Exam() {
		System.out.println("Exam is over");
	}
}
class Students extends Sems implements Labs,Theorys{
	public void assignment() {
		System.out.println("Assigment is finished");
	}
	public void practical() {
		System.out.println("Lab is finished");
	}
}
public class Hybrid {
	public static void main(String [] args) {
		Students s=new Students();
		s.assignment();
		s.practical();
		s.Exam();
	}
}
