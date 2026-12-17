import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 537</br>
 * Artificial Intelligence?</br>
 * Inputs will begin with U=, P= or I=. There will be two of them. Output the
 * calculation of the other.
 */
public class P00537 {
//public class Main {

	public static void main(String[] args) throws Exception {
		new P00537().run();
//		new Main().run();
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(in.readLine());
		for (int t = 0; t < T; t++) {
			String line = in.readLine();
			int uIndex = line.indexOf("U=");
			int pIndex = line.indexOf("P=");
			int iIndex = line.indexOf("I=");
			System.out.printf("Problem #%d%n", t + 1);
			if (line.contains("U=")) {
				String U = line.substring(uIndex + 2, line.indexOf("V", uIndex));
				double u = convert(U);
				if (line.contains("I=")) {
					// U and I
					String I = line.substring(iIndex + 2, line.indexOf("A", iIndex));
					double i = convert(I);
					System.out.printf("P=%.2fW%n", u * i);
				} else {
					// U and P
					String P = line.substring(pIndex + 2, line.indexOf("W", pIndex));
					double p = convert(P);
					System.out.printf("I=%.2fA%n", p / u);
				}
			} else {
				// I and P
				String I = line.substring(iIndex + 2, line.indexOf("A", iIndex + 2));
				double i = convert(I);
				String P = line.substring(pIndex + 2, line.indexOf("W", pIndex));
				double p = convert(P);
				System.out.printf("U=%.2fV%n", p / i);
			}
			System.out.println();
		}
		in.close();
	}

	double convert(String input) {
		double value = 0.0;
		char last = input.charAt(input.length() - 1);
		if (last == 'm') {
			value = Double.parseDouble(input.substring(0, input.length() - 1)) / 1000.;
		} else if (last == 'k') {
			value = Double.parseDouble(input.substring(0, input.length() - 1)) * 1000.;
		} else if (last == 'M') {
			value = Double.parseDouble(input.substring(0, input.length() - 1)) * 1000000.;
		} else {
			value = Double.parseDouble(input);
		}
		return value;
	}

}
