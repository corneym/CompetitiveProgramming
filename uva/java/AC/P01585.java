import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa 1585</br>
 * Score</br>
 * Process a string of O and X. Successive O increase score, 1, 2, 3 etc. X
 * resets. Calculate total O score.
 */
public class P01585 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(in.readLine());
		for (int i = 0; i < N; i++) {
			char[] chars = in.readLine().toCharArray();
			int total = 0;
			int score = 0;
			for (int j = 0; j < chars.length; j++) {
				if (chars[j] == 'O') {
					score++;
					total += score;
				} else {
					score = 0;
				}
			}
			System.out.println(total);
		}
		in.close();
	}
}
