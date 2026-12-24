package methods;
class Cgpa{
	double cgpa;
	Cgpa(double cgpa){
		this.cgpa=cgpa;
	}
	void display() {
		System.out.println(cgpa);
	}
}
public class Constructor {
	String name;
	int reg;
	String dept;
	Constructor(String name1,int reg,String dept){
		this.name=name1;
		this.reg=reg;
		this.dept=dept;
	}
	Constructor(){
		
	}
	void display() {
		System.out.println(this.name);
		System.out.println(this.reg);
		System.out.println(this.dept);
	}
	
	public static void main(String[] args) {
		Constructor obj=new Constructor("Yoghes",711724163,"IT");
		Cgpa cgpa=new Cgpa(8.5);
		cgpa.display();
		Constructor dup=new Constructor();
		dup.name=obj.name;
		dup.reg=obj.reg;
		dup.dept=obj.dept;
		obj.display();
		dup.display();
	}
}
