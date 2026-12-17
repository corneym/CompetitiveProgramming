import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;

/**
 * UVa Problem 11572</br>
 * Unique Snowflakes</br>
 * Read a stream of numbers and count the unique numbers. NO!</br>
 * Keep track of longest stream of unique numbers. But that is problematic if a
 * number repeats but is in a longer later sequence.</br>
 * 1 2 3 5 11 12 444 2 6 7 15</br>
 * 2 can be in the longest sequence starting from 3.</br>
 * There are many corner cases here.
 */
public class P11572 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(in.readLine().trim());
		for (int t = 0; t < T; t++) {
			int N = Integer.parseInt(in.readLine().trim());
			int max = 0;
			HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
			int start = 0;
			int size = 0;
			for (int i = 0; i < N; i++) {
				int val = Integer.parseInt(in.readLine().trim());
				if (!map.containsKey(val)) {
					map.put(val, i);
				} else {
					size = i - start;
					if (size > max) {
						max = size;
					}
					start = Math.max(start, map.get(val) + 1);
					map.put(val, i);
				}
			}
			size = N - start;
			if (size > max) {
				max = size;
			}
			System.out.println(max);
		}
		in.close();
	}
}
