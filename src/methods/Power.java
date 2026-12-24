package methods;

import java.util.Scanner;

public class Power {
	static int compute(int a,int b) {
		if(b==1) {
			return a;
		}
		else {
			return a*compute(a,b-1);
		}
		
	}

	public static void main(String[] args) {
		Scanner in =new Scanner(System.in);
		int a=in.nextInt();
		int b=in.nextInt();
		System.out.print(compute(a,b));
	}

}
