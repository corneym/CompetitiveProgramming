import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.TreeSet;

/**
 * UVa Problem P01449.java</br>
 * ...</br>
 * 
 * @author Malcolm Corney
 * @version 0.1 - 18/11/2025 AC on 3rd attempt (compile error, WA because output
 *          order was borked even though I knew the order it had to be. Lesson =
 *          Don't try to solve in a faculty meeting.
 */
public class P01449 {
//public class Main {

	public static void main(String[] args) throws Exception {
		new P01449().run();
//		new Main().run();
	}

	int[] b;
	TreeSet<Target> results;
	ArrayList<Target> seq;

	void kmpPreprocess(int m, char[] P) {
		int i = 0, j = -1;
		b[0] = -1;
		while (i < m) {
			while (j >= 0 && P[i] != P[j]) {
				j = b[j];
			}
			i++;
			j++;
			b[i] = j;
		}
	}

	void kmpSearch(int n, int m, char[] T, char[] P, int N) {
		int i = 0, j = 0;
		Target t = seq.get(N);
		while (i < n) {
			while (j >= 0 && T[i] != P[j]) {
				j = b[j];
			}
			i++;
			j++;
			if (j == m) {
				t.count++;
				// System.out.printf("Pattern is found at index %d in Text%n", i - j);
				j = b[j];
			}
		}
		results.add(t);
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		int S = Integer.parseInt(in.readLine());
		while (S != 0) {
			char[][] targets = new char[S][];
			results = new TreeSet<Target>();
			seq = new ArrayList<Target>();
			int[] lens = new int[S];
			for (int i = 0; i < S; i++) {
				String str = in.readLine();
				Target t = new Target(str, i);
				seq.add(t);
				targets[i] = str.toCharArray();
				lens[i] = str.length();
			}
			char[] string = in.readLine().toCharArray();
			for (int i = 0; i < S; i++) {
				b = new int[1000000];
				kmpPreprocess(lens[i], targets[i]);
				kmpSearch(string.length, lens[i], string, targets[i], i);
			}
			int max = results.first().count;
			System.out.println(max);
			for (Target t : results) {
				if (t.count == max) {
					System.out.printf("%s%n", t.target);
				}
			}
			S = Integer.parseInt(in.readLine());
		}
		in.close();
		out.close();
	}

}

class Target implements Comparable<Target> {
	int count;
	int order;
	String target;

	public Target(String s, int ord) {
		target = s;
		order = ord;
		count = 0;
	}

	@Override
	public int compareTo(Target o) {
		if (count == o.count) {
			return order - o.order;
		}
		return o.count - count;
	}

	@Override
	public String toString() {
		return String.format("%s - %d", target, count);
	}
}
