package methods;
class Cgpa{
	double cgpa;
	Cgpa(double cgpa){
		this.cgpa=cgpa;
	}
	void display() {
		System.out.print(cgpa);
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
		System.out.println(name);
		System.out.println(reg);
		System.out.println(dept);
	}
	
	public static void main(String[] args) {
		Constructor obj=new Constructor("Yoghes",711724163,"IT");
		Cgpa cgpa=new Cgpa(8.5);
		cgpa.display();
	}

}
