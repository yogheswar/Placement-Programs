package starpattern;

public class Mirrorrhombus {

	public static void main(String[] args) {
		for(int i=3;i>=0;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print(" ");
			}
			for(int k=0;k<4;k++) {
				System.out.print("*");
			}
			System.out.println(" ");
		}
	}

}
