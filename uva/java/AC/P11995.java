import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.LinkedList;
import java.util.PriorityQueue;

/**
 * UVa 11995</br>
 * I Can Guess the Data Structure!</br>
 * 
 * @author corneym
 * 
 */
public class P11995 {
//public class Main {

	public static void main(String[] args) throws IOException {
		new P11995().run();
//		new Main().run();
	}

	class Int implements Comparable<Int> {
		int val;

		Int(int v) {
			val = v;
		}

		@Override
		public int compareTo(Int other) {
			return other.val - val;
		}

		@Override
		public boolean equals(Object obj) {
			Int other = (Int) obj;
			return val == other.val;
		}

		@Override
		public String toString() {
			return String.format("%d", val);
		}

	}

	void run() throws IOException {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

		while (true) {
			String line = in.readLine();
			String[] tokens;
			if (line == null)
				break;

			LinkedList<Integer> queue = new LinkedList<Integer>();
			LinkedList<Integer> stack = new LinkedList<Integer>();
			PriorityQueue<Int> pq = new PriorityQueue<Int>();

			int N = Integer.parseInt(line);
			boolean qOK = true, stOK = true, pqOK = true;
			for (int i = 0; i < N; i++) {
				tokens = in.readLine().split(" ");
				int option = Integer.parseInt(tokens[0]);
				int data = Integer.parseInt(tokens[1]);
				Int Data = new Int(data);
				if (option == 1) {
					queue.add(data);
					stack.add(data);
					pq.add(Data);
				} else {
					int queueFront = queue.poll();
					int stackTop = stack.pollLast();
					Int pqFront = pq.poll();
					// System.out.printf("data=%d q=%d s=%d pq=%s%n", data,
					// queueFront, stackTop, pqFront);
					qOK = qOK && data == queueFront;
					stOK = stOK && data == stackTop;
					pqOK = pqOK && Data.equals(pqFront);
				}
			} // end for
			if (stOK) {
				if (qOK || pqOK) {
					out.println("not sure");
				} else {
					out.println("stack");
				}
			} else if (qOK) {
				if (pqOK) {
					out.println("not sure");
				} else {
					out.println("queue");
				}
			} else if (pqOK) {
				out.println("priority queue");
			} else {
				out.println("impossible");
			}
		}
		out.close();
	}
}
