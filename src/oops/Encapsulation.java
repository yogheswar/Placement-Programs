package oops;
class Bank{
	private String name;
	private int bal;
	public void setname(String name) {
		this.name=name;
	}
	public String getname() {
		return this.name;
	}
	public void setbal(int bal) { //method+
		this.bal=bal;             //data,So it is know as Encapsulation
	}
	public int getbal() {
		return this.bal;
	}
	void withdraw(int withdraw) {
		if(this.bal>=withdraw) {
			this.bal=this.bal-withdraw;
			System.out.println("Transaction successfull");
		}
		else {
			System.out.println("insufficient");
		}
	}
	
}
public class Encapsulation {

	public static void main(String[] args) {
		Bank bank=new Bank();
		bank.setname("Yoghes");
		System.out.println(bank.getname());
		bank.setbal(12000);
		System.out.println(bank.getbal());
		bank.withdraw(3000);
		System.out.println(bank.getbal());
	}

}
