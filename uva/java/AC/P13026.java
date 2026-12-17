import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 13026</br>
 * Search the Khoj</br>
 * Search through list of strings. Compare to target string. Maximum of one
 * charcter difference is OK.
 */
public class P13026 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(in.readLine());
		for (int t = 1; t <= T; t++) {
			int N = Integer.parseInt(in.readLine());
			String[] numbers = new String[N];
			for (int i = 0; i < N; i++) {
				numbers[i] = in.readLine();
			}
			String target = in.readLine();
			System.out.printf("Case %d:%n", t);
			for (int i = 0; i < N; i++) {
				boolean ok = true;
				int faults = 0;
				for (int j = 0; ok && j < target.length(); j++) {
					if (target.charAt(j) != numbers[i].charAt(j)) {
						faults++;
					}
					ok = faults <= 1;
				}
				if (ok) {
					System.out.println(numbers[i]);
				}
			}
		}
		in.close();
	}
}
