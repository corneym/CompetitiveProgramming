import java.util.Scanner;

/**
 * UVa Problem 00272</br>
 * TEX QUotes</br>
 * Trivial question. Convert double quotes to doubled single quotes.
 */
public class P00272 {
//public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		boolean open = false;
		while (in.hasNextLine()) {
			String line = in.nextLine();
			char[] text = line.toCharArray();
			for (int i = 0; i < text.length; i++) {
				char ch = text[i];
				if (ch == '"') {
					System.out.print(open ? "''" : "``");
					open = !open;
				} else {
					System.out.print(ch);
				}
			}
			System.out.println();
		}
		in.close();
	}
}
