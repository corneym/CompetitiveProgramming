import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 12658</br>
 * Character Recognition</br>
 * Look across characters in a grid to work out the differences between a 1, 2
 * or 3. Very straightforward.
 */
public class P12658 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(in.readLine());
		char[][] chars = new char[5][N * 4];
		for (int i = 0; i < 5; i++) {
			chars[i] = in.readLine().toCharArray();
		}
		for (int i = 0; i < N; i++) {
			if (chars[0][i * 4] == '*') {
				// it cannot be a 1
				if (chars[3][i * 4] == '*') {
					System.out.print("2");
				} else {
					System.out.print("3");
				}
			} else {
				System.out.print("1");
			}
		}
		System.out.println();
		in.close();
	}

}
