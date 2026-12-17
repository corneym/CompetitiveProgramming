import java.util.Scanner;

/**
 * UVa Problem 10550</br>
 * Combination Lock</br>
 * Confusing problem statement. For each pair of numbers, add 40 to first,
 * subtract second, take modulus 40.
 */
public class P10550 {
//public class Main { 

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int a = in.nextInt(), b = in.nextInt(), c = in.nextInt(), d = in.nextInt();
		while (a != 0 || b != 0 || c != 0 || d != 0) {
			int ab = (40 + a - b) % 40;
			int bc = (40 + c - b) % 40;
			int cd = (40 + c - d) % 40;
			System.out.println(1080 + (ab + bc + cd) * 9);
			a = in.nextInt();
			b = in.nextInt();
			c = in.nextInt();
			d = in.nextInt();
		}
		in.close();
	}
}