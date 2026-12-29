package oops;
import java.util.*;
public class errorhandling {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.print(a/b);
		}
		catch(ArithmeticException e) {
			System.out.print("It is infinity.Provide valid number"+e);
		}
		catch(InputMismatchException e) {
			System.out.print("Error"+e);
		}

	}

}
