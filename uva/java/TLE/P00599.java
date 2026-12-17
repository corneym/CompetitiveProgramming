import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/**
 * UVa Problem 00599</br>
 * The Forrest for the Trees</br>
 * Edges of a graph are given. Nodes are given. Count the number of "sets" of
 * nodes with more than one node (tree) and only 1 node (acorn). Report. Looks
 * like a Disjoint Set may be feasible here.
 */
public class P00599 {
//public class Main {

	public static void main(String[] args) throws Exception {
		new P00599().run();
//		new Main().run();
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(in.readLine());
		for (int t = 0; t < T; t++) {

			// read edges until *s
			ArrayList<String> edges = new ArrayList<String>();
			String line = in.readLine();
			while (!line.startsWith("*")) {
				edges.add(line);
				line = in.readLine();
			}

			// read nodes - map letter to integer
			String[] tokens = in.readLine().split(",");
			HashMap<String, Integer> map = new HashMap<String, Integer>();
			for (int i = 0; i < tokens.length; i++) {
				map.put(tokens[i], i);
			}

			// setup a disjoint set
			DisjointSet set = new DisjointSet(tokens.length);
			for (String edge : edges) {
				String from = edge.substring(1, 2);
				String to = edge.substring(3, 4);
				set.union(map.get(from), map.get(to));
			}

			// output results
			HashSet<Integer> components = new HashSet<Integer>();
			int acorns = 0;
			for (int i = 0; i < set.N; i++) {
				components.add(set.id[set.find(i)]);
				if (set.size[set.find(i)] == 1) {
					acorns++;
				}
			}
			System.out.printf("There are %d tree(s) and %d acorn(s).%n", components.size() - acorns, acorns);
		}
		in.close();
	}

	class DisjointSet {

		int[] id;
		int[] size;
		int N;

		DisjointSet(int N) {
			this.N = N;
			id = new int[N];
			size = new int[N];
			for (int i = 0; i < N; i++) {
				id[i] = i;
				size[i] = 1;
			}
		}

		public void union(int p, int q) {
			int i = find(p);
			int j = find(q);
			if (i == j)
				return;
			if (size[i] < size[j]) {
				id[i] = j;
				size[j] += size[i];
			} else {
				id[j] = i;
				size[i] += size[j];
			}
		}

		private int find(int p) {
			while (p != id[p]) {
				id[p] = id[id[p]];
				p = id[p];
			}
			return p;
		}
	}
}
