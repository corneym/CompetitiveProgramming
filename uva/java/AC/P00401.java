import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Scanner;

/**
 * UVa 401 - Palindromes
 * 
 * @author Malcolm. Created 28/06/2012.
 */
public class P00401 {

	HashMap<Character, Character> mirrors;

	P00401() {
		// Main() {
		mirrors = new HashMap<Character, Character>();
		mirrors.put('A', 'A');
		mirrors.put('E', '3');
		mirrors.put('H', 'H');
		mirrors.put('I', 'I');
		mirrors.put('J', 'L');
		mirrors.put('L', 'J');
		mirrors.put('M', 'M');
		mirrors.put('O', 'O');
		mirrors.put('S', '2');
		mirrors.put('T', 'T');
		mirrors.put('U', 'U');
		mirrors.put('V', 'V');
		mirrors.put('W', 'W');
		mirrors.put('X', 'X');
		mirrors.put('Y', 'Y');
		mirrors.put('Z', '5');
		mirrors.put('1', '1');
		mirrors.put('2', 'S');
		mirrors.put('3', 'E');
		mirrors.put('5', 'Z');
		mirrors.put('8', '8');
	}

	public static void main(String[] args) {
		new P00401().run();
		// new Main().run();
	}

	private void run() {
		Scanner in = new Scanner(new InputStreamReader(System.in));
		while (in.hasNextLine()) {
			String word = in.nextLine().trim();
			char[] letters = word.toCharArray();
			boolean palindrome = isPalindrome(letters);
			boolean mirror = isMirror(letters);

			if (palindrome) {
				if (mirror) {
					System.out.printf("%s is a mirrored palindrome.%n", word);
				} else {
					System.out.printf("%s is a regular palindrome.%n", word);
				}
			} else {
				if (mirror) {
					System.out.printf("%s is a mirrored string.%n", word);
				} else {
					System.out.printf("%s is not a palindrome.%n", word);
				}
			}
		}
		in.close();
	}

	private boolean isMirror(char[] letters) {
		boolean mirror = true;
		int forward = 0;
		int backward = letters.length - 1;
		while (mirror && backward >= forward) {
			if (mirrors.containsKey(letters[forward])) {
				mirror = mirror && (letters[backward] == mirrors.get(letters[forward]));
			} else {
				mirror = false;
			}
			forward++;
			backward--;
		}
		return mirror;
	}

	private boolean isPalindrome(char[] letters) {
		boolean palindrome = true;
		int forward = 0;
		int backward = letters.length - 1;
		while (palindrome && backward >= forward) {
			palindrome = palindrome && (letters[forward] == letters[backward]);
			forward++;
			backward--;
		}
		return palindrome;
	}
}
