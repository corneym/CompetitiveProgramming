import java.util.Scanner;

/**
 * UVa Problem 01124</br>
 * Celebrity Jeopardy</br>
 * Echo the input as output
 */
public class P01124 {
//public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		while (in.hasNextLine()) {
			System.out.println(in.nextLine());
		}
		in.close();
	}
}
