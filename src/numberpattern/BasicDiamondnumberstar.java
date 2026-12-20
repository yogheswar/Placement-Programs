package numberpattern;

public class BasicDiamondnumberstar {

	public static void main(String[] args) {
		int num=1;
		int row=4;
		for(int i=1;i<=row;i++) {
			int len=2*i-1;
			for(int j=1;j<=len;j++) {
				if(j%2==0) {
					System.out.print("*");
				}
				else {
					System.out.print(num);
				}
			}
			num++;
			System.out.println();
		}
		num=3;
		for(int i=row-1;i>0;i--) {
			int len=2*i-1;
			for(int j=1;j<=len;j++) {
				if(j%2==0) {
					System.out.print("*");
				}
				else {
					System.out.print(num);
				}
			}
			num--;
			System.out.println();
		}

	}

}
 	