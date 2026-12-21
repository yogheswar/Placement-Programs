package array;
import java.util.*;
public class zigzag {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int rows=sc.nextInt();
		int cols=sc.nextInt();
		int[][] arr=new int[rows][cols];
		int total=0;
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				if(i==0||i==rows-1||(i+j)==cols-1) {
					total=total+arr[i][j];
				}
			}
		}
		System.out.print(total);

	}

}
