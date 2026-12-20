
package numberpattern;

public class numberstarswaptwoandthree {

    public static void main(String[] args) {

        int row = 5;

        for (int i = 1; i <= row; i++) {

            int start = (i - 1) * row + 1;

            if (i == 2) {
                start = 2 * row + 1;
            }
            else if (i == 3) {
                start = row + 1;
            }

            for (int j = 1; j <= row; j++) {

                System.out.print(start);

                if (j < row) {
                    System.out.print("*");
                }

                start++;
            }

            System.out.println();
        }
    }
}
