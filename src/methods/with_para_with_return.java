package methods;
import java.util.*;
class Project{
	void report() {
		System.out.print("Report Submitted");
	}
}
class Holiday{
	void greet() {
	System.out.println("Students are happy");
	}
}
public class with_para_with_return { //without paramter_with return type
	int add() {
		int a=1;
		int b=2;
		return a+b;
	}
	public static void main(String[] args) {
		with_para_with_return obj=new with_para_with_return();
		System.out.println(obj.add());
		Holiday hd=new Holiday();
		hd.greet();
		Project p=new Project();
		p.report();
		
}
}
