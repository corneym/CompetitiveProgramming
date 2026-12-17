import java.util.Scanner;

/**
 * UVa Problem 12356</br>
 * Army Buddies</br>
 * Contiguous groups of numbers are removed from a doubly linked list. Need to
 * keep track of head and tail of the numbers that remain.</br>
 * TLE!!
 */
public class P12356 {
//public class Main {

	public static void main(String[] args) throws Exception {
		Scanner in = new Scanner(System.in);
		int S = in.nextInt();
		int B = in.nextInt();
		while (S != 0 && B != 0) {
			int[] leftLink = new int[S + 2];
			int[] rightLink = new int[S + 2];
			for (int i = 0; i < S + 2; i++) {
				leftLink[i] = i - 1;
				rightLink[i] = i + 1;
			}

			for (int i = 0; i < B; i++) {
				int L = in.nextInt();
				int R = in.nextInt();
				if (leftLink[L] < 1) {
					System.out.print("* ");
				} else {
					System.out.printf("%d ", leftLink[L]);
				}
				if (rightLink[R] > S) {
					System.out.println("*");
				} else {
					System.out.printf("%d%n", rightLink[R]);
				}
				leftLink[rightLink[R]] = leftLink[L];
				rightLink[leftLink[L]] = rightLink[R];
			}
			System.out.println("-");

			// get next
			S = in.nextInt();
			B = in.nextInt();
		}
		in.close();
	}
}
