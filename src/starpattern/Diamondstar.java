package starpattern;

import java.util.Scanner;

public class Diamondstar {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int row=sc.nextInt();
		int col=row*2-1;
		int left=0;
		int right=0;
		for(int i=1;i<=row;i++) {
			int gap=row-i;
			for(int j=1;j<=gap;j++) {
				System.out.print(" ");
			}
			if(i==1) {
				System.out.print("*");
				System.out.println(" ");
			}
			else if(i==row) {
				for(int k=1;k<=col;k++) {
					System.out.print("*");
				}
				System.out.println(" ");
			}
			else {
			left=row-i+1;
			right=row+i-1;
			for(int m=left;m<=right;m++) {
			    if(left==right){
			        
			    }
			    else {
			    	System.out.print("*");
			    }
			}
			System.out.println(" ");
			}
		}
		for(int n=1;n<row;n++) {
			for(int o=1;o<=n;o++) {
				System.out.print(" ");
			}
			for(int p=left;p<=right;p++) {
				System.out.print("*");
			}
			System.out.println(" ");
			left=left+1;
			right=right-1;
		}

	}

}
