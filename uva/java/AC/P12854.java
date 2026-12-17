import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 12854</br>
 * Automated Checking Machine</br>
 * Read two lines at a time, break into 0s and 1s. Check that the two arrays
 * complement each other.
 */
public class P12854 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String line1, line2;
		while ((line1 = in.readLine()) != null) {
			line2 = in.readLine();
			String[] list1 = line1.split(" ");
			String[] list2 = line2.split(" ");
			boolean ok = true;
			for (int i = 0; ok && i < list1.length; i++) {
				ok = list1[i].equals("0") && list2[i].equals("1") || list1[i].equals("1") && list2[i].equals("0");
			}
			System.out.printf("%s%n", ok ? "Y" : "N");
		}
		in.close();
	}
}
