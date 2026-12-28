package oops;
class kingdom{
	void arasan() {
		System.out.println("Rajathi Rajan");
	}
}
class Prince extends kingdom{
	void ilavarasan() {
		System.out.println("ram");
	}
}
class Princess extends kingdom{
	void ilavarasi() {
		System.out.println("Seethai");
	}
}
public class king {

	public static void main(String[] args) {
		Prince obj1=new Prince();
		obj1.ilavarasan();
		obj1.arasan();
		Princess obj2=new Princess();
		obj2.ilavarasi();
		obj2.arasan();

	}

}
