package numberpattern;

import java.util.Scanner;

public class Internalvarsitysquarepattern {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int row=sc.nextInt();
		int col=row-1;
		for(int i=1;i<=row;i++) {
			for(int j=1;j<=col;j++) {
				if(i==1||i==row||j==1||j==col) {
					System.out.print("3");
				}
				else {
					System.out.print(i-1);
				}
			}
			System.out.println();
		}
		sc.close();

	}

}
