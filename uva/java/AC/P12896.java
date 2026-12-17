import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 12896</br>
 * Mobile SMS</br>
 * Given list of key presses and list of how many times, output a message. Looks
 * simple enough.
 */
public class P12896 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(in.readLine());
		for (int t = 0; t < T; t++) {
			int N = Integer.parseInt(in.readLine());
			char[] keys = in.readLine().toCharArray();
			char[] presses = in.readLine().toCharArray();
			char ch = ' ';
			for (int i = 0; i < N * 2; i += 2) {
				switch (keys[i] - '0') {
				case 0:
					ch = " ".charAt(presses[i] - '1');
					break;
				case 1:
					ch = ".,?\"".charAt(presses[i] - '1');
					break;
				case 2:
					ch = "abc".charAt(presses[i] - '1');
					break;
				case 3:
					ch = "def".charAt(presses[i] - '1');
					break;
				case 4:
					ch = "ghi".charAt(presses[i] - '1');
					break;
				case 5:
					ch = "jkl".charAt(presses[i] - '1');
					break;
				case 6:
					ch = "mno".charAt(presses[i] - '1');
					break;
				case 7:
					ch = "pqrs".charAt(presses[i] - '1');
					break;
				case 8:
					ch = "tuv".charAt(presses[i] - '1');
					break;
				case 9:
					ch = "wxyz".charAt(presses[i] - '1');
					break;
				}
				System.out.print(ch);
			}
			System.out.println();
		}
		in.close();
	}
}
