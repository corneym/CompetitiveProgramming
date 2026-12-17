import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 13181</br>
 * Sleeping in hostels</br>
 * Scan a string to find the maximum gap between two X's. Do some manipulation
 * based on findings.
 */
public class P13181 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String line;
		while ((line = in.readLine()) != null) {
			int one = 0;
			int two = line.indexOf('X');
			int diff = two - one - 1;
			int maxDiff = diff;
			int mid = 0;
			one = two;
			for (int i = one + 1; i < line.length(); i++) {
				if (line.charAt(i) == 'X') {
					two = i;
					mid = (one + two) / 2;
					diff = Math.min(mid - one - 1, two - mid - 1);
					maxDiff = Math.max(maxDiff, diff);
					one = two;
				}
			}
			diff = line.length() - 1 - one - 1;
			maxDiff = Math.max(maxDiff, diff);
			System.out.println(maxDiff);
		}
		in.close();
	}

}
