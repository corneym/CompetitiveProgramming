import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 10810</br>
 * Ultra-QuickSort</br>
 * How many swaps in a sort? Number of swaps can be caclulated from number of
 * values less than each number in the array. This is O(N^2). It is not fast
 * enough i.e. TLE? Needs O(N log N). Another similar problem (P11495) for
 * counting the swaps required mergesort. Mergesort AC. WA intially due to
 * problem space. Number of swaps overflows int. long type does not overflow.
 */
public class P10810 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(in.readLine());
		while (N != 0) {
			int[] values = new int[N];
			for (int i = 0; i < N; i++) {
				values[i] = Integer.parseInt(in.readLine());
			}
			long swaps = 0;

			swaps = mergeSort(values, 0, N - 1);
			System.out.println(swaps);

			// get next
			N = Integer.parseInt(in.readLine());
		}
		in.close();
	}

	static long mergeSort(int[] values, int left, int right) {
		long swaps = 0;
		if (left < right) {
			int mid = (left + right) / 2;
			// recursively sort the left and right halves - O(log N)
			swaps += mergeSort(values, left, mid);
			swaps += mergeSort(values, mid + 1, right);

			swaps += merge(values, left, mid, right);
		}
		return swaps;
	}

	static long merge(int[] values, int left, int mid, int right) {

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
		long swaps = 0;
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
