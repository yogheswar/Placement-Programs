package oops;
interface Theory{
	void assignment();
}
interface Lab{
	void practical();
}
class Student implements Lab,Theory{
	public void assignment() {
		System.out.println("Assigment is finished");
	}
	public void practical() {
		System.out.println("Lab is finished");
	}
}
public class multiple_inheritance {
	public static void main(String [] args) {
		Student s=new Student();
		s.assignment();
		s.practical();
	}
}
