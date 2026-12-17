import java.util.ArrayList;
import java.util.Scanner;

/**
 * UVa Problem 501</br>
 * partially implemented
 */
public class P00501 {

	static ArrayList<Integer> sortedList;

	public static void main(String[] args) throws Exception {
		Scanner in = new Scanner(System.in);
		int T = in.nextInt();
		for (int t = 0; t < T; t++) {
			int M = in.nextInt();
			int N = in.nextInt();
			int[] numbers = new int[M];
			int[] gets = new int[N];
			for (int i = 0; i < M; i++) {
				numbers[i] = in.nextInt();
			}
			for (int j = 0; j < N; j++) {
				gets[j] = in.nextInt();
			}
			sortedList = new ArrayList<Integer>();
			sortedList.add(numbers[0]);
			int numberIndex = 1;
			int getIndex = 0;
			for (int g = 0; g < N; g++) {
				while (sortedList.size() < gets[getIndex]) {
					int insertPoint = find(numbers[numberIndex]);
					sortedList.add(insertPoint, numbers[numberIndex]);
				}
			}
		}
		in.close();
	}

	static int find(int value) {
		return -1;
	}

}
