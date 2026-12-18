package starpattern;
import java.util.*;
public class Halfdiamondstarinverted {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int row=sc.nextInt();
		for(int i=1;i<=row;i++) {
			for(int j=row-1;j>=i;j--) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				System.out.print("*");
			}
			System.out.println(" ");
		}
		for(int m=1;m<row;m++) {
			for(int n=1;n<=m;n++) {
				System.out.print(" ");
			}
			for(int o=row;o>m;o--) {
				System.out.print("*");
			}
			System.out.println(" ");
		}

	}

}
