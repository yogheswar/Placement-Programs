package numberpattern;

public class Basicinctraiangle {

	public static void main(String[] args) {
		int initial=3;
		int row=4;
		for(int i=1;i<=row;i++) {
			int num=row+initial-1;
			for(int j=row;j>=i;j--) {
				System.out.print(num);
			}
			System.out.println();
			initial=initial-1;
		}

	}

}
