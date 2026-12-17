import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;

public class P10887 {
//public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(in.readLine());
		for (int t = 1; t <= T; t++) {
			String[] tokens = in.readLine().split(" ");
			int A = Integer.parseInt(tokens[0]);
			int B = Integer.parseInt(tokens[1]);
			String[] langA = new String[A];
			String[] langB = new String[B];
			for (int a = 0; a < A; a++) {
				langA[a] = in.readLine();
			}
			for (int b = 0; b < B; b++) {
				langB[b] = in.readLine();
			}
			HashSet<String> set = new HashSet<String>();
			for (int a = 0; a < A; a++) {
				for (int b = 0; b < B; b++) {
					set.add(langA[a] + langB[b]);
				}
			}
			System.out.printf("Case %d: %d%n", t, set.size());
		}
		in.close();
	}

}
