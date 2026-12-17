import java.util.Scanner;

/**
 * UVa Problem 356</br>
 * Square Pegs and Round Holes</br>
 * How many grid squares does a circle travel through? How many untouched grid
 * squares are inside the circle.
 */
public class P00356 {
//public class Main {

	public static void main(String[] args) {
		new P00356().run();
//		new Main().run();
	}

	private void run() {
		Scanner in = new Scanner(System.in);
		boolean first = true;
		while (in.hasNextInt()) {
			int N = in.nextInt();
			int touching = (N - 1) * 8 + 4;
			int bound = 0;
			N--;
			// taken from The On-Line Encylopedia of Integer Sequences -
			// https://oeis.org/search?q=0+4+12+24+52+76+112+148+192&language=english&go=Search
			for (int i = 1; i <= N; i++) {
				bound += (int) Math.floor(Math.sqrt((N + 0.5) * (N + 0.5) - i * i));
			}
			bound = 4 * bound;
			if (!first) {
				System.out.println();
			}
			System.out.printf(
					"In the case n = %d, %d cells contain segments of the circle.%nThere are %d cells completely contained in the circle.%n",
					N + 1, touching, bound);
			first = false;
		}
		in.close();
	}

}
