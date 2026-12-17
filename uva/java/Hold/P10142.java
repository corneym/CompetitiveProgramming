import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 10142</br>
 * Australian Voting</br>
 * Find an election winner.
 */
public class P10142 {

	public static void main(String[] args) throws Exception {
		new P10142().run();
	}

	private void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(in.readLine());
		in.close();
		while (T-- > 0) {
			in.readLine();
			int N = Integer.parseInt(in.readLine());

			// list candidates and get their names
			Candidate[] candidates = new Candidate[N];
			for (int i = 0; i < N; i++) {
				candidates[i] = new Candidate(in.readLine());
			}

			// read votes and attach to candidates

			boolean found = false;
			while (!found) {

			}
		}
	}

}

class Candidate {
	String name;

	public Candidate(String name) {
		this.name = name;
	}
}