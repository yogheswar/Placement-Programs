package starpattern;

import java.util.Scanner;

public class Hollowpyramid {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int row=sc.nextInt();
		int col=row*2-1;
		int left,right;
		for(int i=1;i<=row;i++) {
			int gap=row-i;
			for(int j=1;j<=gap;j++) {
				System.out.print(" ");
			}
			if(i==1) {
				System.out.print("*");
			}
			else if(i==row) {
				for(int k=1;k<=col;k++) {
					System.out.print("*");
				}
				break;
			}
			left=row-i+1;
			right=row+i-1;
			for(int m=left;m<=right;m++) {
			    if(left==right){
			        
			    }
				else if(m==left||m==right) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println(" ");
		}
		sc.close();

	}

}
