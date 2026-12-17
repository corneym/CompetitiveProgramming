import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 11933</br>
 * Splitting Numbers</br>
 * Took a while to find the meaning of the problem definition but once found
 * this can be done by converting the inut number to bits. Then work back
 * through the bits, setting a bit in <i>a</i> or <i>b</i> if it is the 1st,
 * 3rd, 5th etc. or 2nd, 4th etc. least significant bit.</br>
 * AC!!
 */
public class P11933 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(in.readLine());
		while (n != 0) {
			int a = 0;
			int b = 0;
			boolean oddBit = true;
			int addend = 1;
			for (int i = 31; n > 0 && i >= 0; i--) {
				boolean bitSet = n % 2 == 1;
				n /= 2;
				if (bitSet) {
					if (oddBit) {
						a += addend;
					} else {
						b += addend;
					}
					oddBit = !oddBit;
				}
				addend *= 2;
			}
			System.out.printf("%d %d%n", a, b);
			n = Integer.parseInt(in.readLine());
		}
		in.close();
	}

}
