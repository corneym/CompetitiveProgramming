import java.util.LinkedList;
import java.util.Scanner;

/**
 * Unlock The Lock - UVa 12160
 * 
 * @author Malcolm. Created 06/06/2013.
 */
public class P12160 {

	public static void main(String[] args) {
		new P12160().run();
		// new Main().run();
	}

	void run() {
		Scanner in = new Scanner(System.in);
		int test = 1;
		while (true) {
			int start = in.nextInt();
			int goal = in.nextInt();
			int numAdj = in.nextInt();
			if (start == 0 && goal == 0 && numAdj == 0) {
				break;
			}
			int[] adj = new int[numAdj];
			for (int i = 0; i < numAdj; i++) {
				adj[i] = in.nextInt();
			}

			boolean[] visited = new boolean[10000];
			visited[start] = true;
			LinkedList<Lock> queue = new LinkedList<Lock>();
			Lock lock = new Lock(start, 0);
			queue.add(lock);

			boolean found = false;

			while (!queue.isEmpty()) {
				Lock current = queue.poll();
				if (current.value == goal) {
					System.out.printf("Case %d: %d%n", test++, current.steps);
					found = true;
					break;
				}
				for (int i = 0; i < numAdj; i++) {
					int next = (current.value + adj[i]) % 10000;
					if (!visited[next]) {
						visited[next] = true;
						queue.add(new Lock(next, current.steps + 1));
					}
				}
			}
			if (!found) {
				System.out.printf("Case %d: Permanently Locked%n", test++);
			}
		}
		in.close();
	}

	class Lock {
		int value;
		int steps;

		Lock(int val, int st) {
			value = val;
			steps = st;
		}
	}
}
