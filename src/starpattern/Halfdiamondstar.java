package starpattern;

import java.util.Scanner;

public class Halfdiamondstar {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int row=sc.nextInt();
		for(int i=1;i<=row;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println(" ");
		}
		for(int k=1;k<row;k++) {
			for(int m=row-1;m>=k;m--) {
				System.out.print("*");
			}
			System.out.println(" ");
		}

	}

}
