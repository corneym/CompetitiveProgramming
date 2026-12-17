import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.HashSet;

/**
 * UVa Problem 11849</br>
 * CD</br>
 * 
 * @author corneym - 16/7/2014. <br>
 *         Count the number of HashSet collisions.
 * 
 */
public class P11849 {
	// public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

		while (true) {
			String[] tokens = in.readLine().split(" ");
			int M = Integer.parseInt(tokens[0]);
			int N = Integer.parseInt(tokens[1]);
			if (M == 0 && N == 0)
				break;
			HashSet<Integer> set = new HashSet<Integer>();
			for (int i = 0; i < M; i++) {
				set.add(Integer.parseInt(in.readLine()));
			}
			int collisions = 0;
			for (int i = 0; i < N; i++) {
				if (!set.add(Integer.parseInt(in.readLine()))) {
					collisions++;
				}
			}
			out.println(collisions);
		}
		out.close();
	}
}
