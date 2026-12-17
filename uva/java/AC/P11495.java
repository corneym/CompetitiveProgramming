import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 11495</br>
 * Bubbles and Buckets</br>
 * How many swaps in a bubble sort? Output different name depending on odd or
 * even number of swaps. Number of swaps can be caclulated from number of values
 * less than each number in the array. This is O(N^2). Will it be fast enough or
 * TLE? O(N^2) is TLE. Needs O(N log N)? Another similar problem (P10810) for
 * counting the swaps required mergesort. Mergesort AC.
 */
public class P11495 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String[] tokens = in.readLine().split(" ");
		int N = Integer.parseInt(tokens[0]);
		while (N != 0) {
			int[] values = new int[N];
			for (int i = 0; i < N; i++) {
				values[i] = Integer.parseInt(tokens[i + 1]);
			}
			int swaps = 0;

			// These loops can count the swaps in O(N^2) time.
			/*
			 * for (int i = 0; i < N - 1; i++) { for (int j = i + 1; j < N; j++) { if
			 * (values[j] < values[i]) { swaps++; } } }
			 */

			swaps = mergeSort(values, 0, N - 1);
//			System.out.println(swaps);

			System.out.printf("%s%n", swaps % 2 == 0 ? "Carlos" : "Marcelo");

			// get next
			tokens = in.readLine().split(" ");
			N = Integer.parseInt(tokens[0]);
		}

		in.close();
	}

	static int mergeSort(int[] values, int left, int right) {
		int swaps = 0;
		if (left < right) {
			int mid = (left + right) / 2;
			// recursively sort the left and right halves - O(log N)
			swaps += mergeSort(values, left, mid);
			swaps += mergeSort(values, mid + 1, right);

			swaps += merge(values, left, mid, right);
		}
		return swaps;
	}

	static int merge(int[] values, int left, int mid, int right) {

		// calculate number of elements in left and right subarrays
		int nLeft = mid - left + 1;
		int nRight = right - mid;

		// make new arrays for left and right portions
		int[] leftValues = new int[nLeft];
		int[] rightValues = new int[nRight];
		for (int i = 0; i < nLeft; i++) {
			leftValues[i] = values[left + i];
		}
		for (int j = 0; j < nRight; j++) {
			rightValues[j] = values[mid + 1 + j];
		}

		// start merging
		int swaps = 0;
		int i = 0, j = 0, k = left;
		while (i < nLeft && j < nRight) {
			// if value at front of left is less than value at front of right, no swap
			// needed.
			if (leftValues[i] <= rightValues[j]) {
				values[k++] = leftValues[i++];
			} else {
				values[k++] = rightValues[j++];
				swaps += nLeft - i; // ???
			}
		}

		// merge remaining elements of the non-empty list
		while (i < nLeft) {
			values[k++] = leftValues[i++];
		}
		while (j < nRight) {
			values[k++] = rightValues[j++];
		}

		return swaps;
	}
}
