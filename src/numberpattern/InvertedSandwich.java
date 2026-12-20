package numberpattern;

public class InvertedSandwich {

	public static void main(String[] args) {
		int num=2;
		int row=4;
		for(int i=1;i<=row;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(num);
				
			}
			num++;
			System.out.println();
		}
		num=2;
		for(int i=1;i<=row;i++) {
			int dec=row+num-1;
			for(int j=row;j>=i;j--) {
				System.out.print(dec);
			}
			num--;
			System.out.println();
		}

	}

}
