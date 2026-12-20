package numberpattern;

public class Numberandstar {

	public static void main(String[] args) {
		int row=4;
		int col=7;
		int num=1;
		for(int i=1;i<=row;i++) {
			for(int j=1;j<=col;j++) {
				if(j%2==0) {
					System.out.print("*");
					num=num-1;
				}
				else {
					System.out.print(num);
				}
				num++;
			}
			System.out.println();
		}

	}

}
