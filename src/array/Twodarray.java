package array;

import java.util.Scanner;

public class Twodarray {

	public static void main(String[] args) {
		int row=3;
		int col=3;
		Scanner sc=new Scanner(System.in);
		int[][] arr=new int[row][col];
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<row;i++) {
			System.out.print(arr[i][i]+" ");
		}
	}

}
