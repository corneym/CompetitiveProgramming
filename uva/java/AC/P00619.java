import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigInteger;

/**
 * UVa Problem 619</br>
 * Numerically Speaking</br>
 * Convert base 26 number to 'a-z' or word with maximum 20 letters to base 26.
 * 26^20 > long integer range so BigInteger is necessary. This is quite an ugly
 * problem that took way too long to write. Special formatting required. AC
 * after WA in 2015. Special case required when remainder is 0 (equates to 'z').
 * 
 */
public class P00619 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String line = in.readLine();
		BigInteger zero = BigInteger.ZERO;
		BigInteger twoSix = new BigInteger("26");
		BigInteger remainder;
		BigInteger value, outValue;
		String word;

		while (!line.equals("*")) {
			if (Character.isDigit(line.charAt(0))) {
				value = new BigInteger(line);
				outValue = new BigInteger(line);
				word = "";
				while (value.compareTo(zero) > 0) {
					remainder = value.mod(twoSix);
					value = value.divide(twoSix);

					// special case for 'z'
					if (remainder.compareTo(zero) == 0) {
						word = 'z' + word;
						value = value.subtract(BigInteger.ONE);
					} else {
						int rem = (Integer.parseInt(remainder.toString()) - 1) % 26 + 'a';
						word = ((char) rem) + word;
					}
				}
			} else {
				word = line;
				outValue = BigInteger.ZERO;
				for (int i = 0; i < line.length(); i++) {
					int offset = line.charAt(i) - 'a' + 1;
					String off = "" + offset;
					BigInteger offs = new BigInteger(off);
					outValue = outValue.multiply(twoSix).add(offs);
				}
			}

			// format the number with 1'000s commas.
			String outString = "";
			int len = 0;
			while (outValue.compareTo(zero) > 0) {
				if (len % 3 == 0 && len > 0) {
					outString = "," + outString;
				}
				remainder = outValue.mod(BigInteger.TEN);
				outValue = outValue.divide(BigInteger.TEN);
				outString = remainder + outString;
				len++;
			}
			System.out.printf("%-22s%s%n", word, outString);
			line = in.readLine();
		}
		in.close();
	}
}
