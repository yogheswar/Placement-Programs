package oops;
class Calculator{
	void add(int a,int b) {
		System.out.println(a+b);
	}
	void add(int x,int y,float z) {
		System.out.println(x+y+z);
	}
	void add(float m,float n,float o) {
		System.out.println(m+n+o);
	}
}
public class Polymorphism_overloading {
	public static void main(String[] args) {
	Calculator cal=new Calculator();
	cal.add(1,2);
	cal.add(1,2,3.4f);
	cal.add(2.3f,3.4f,4.5f);
}
}
