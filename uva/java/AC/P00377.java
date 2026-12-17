import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * UVa Problem P00377.java</br>
 * Cowculations</br>
 * Base 4 calculations.</br>
 * AC
 * 
 * @author Malcolm Corney
 * @version 0.1 - 15/11/2024
 */
public class P00377 {
//public class Main {

	public static void main(String[] args) throws Exception {
		new P00377().run();
//		new Main().run();
	}

	int convert(String s) {
		int total = 0;
		int multiplier = 1;
		for (int i = s.length() - 1; i >= 0; i--) {
			switch (s.charAt(i)) {
			case 'V':
				break;
			case 'U':
				total = total + 1 * multiplier;
				break;
			case 'C':
				total = total + 2 * multiplier;
				break;
			case 'D':
				total = total + 3 * multiplier;
				break;
			}
			multiplier *= 4;
		}
		return total;
	}

	void run() throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(System.out);
		int T = Integer.parseInt(in.readLine());
		out.println("COWCULATIONS OUTPUT");
		for (int t = 0; t < T; t++) {
			String s1 = in.readLine();
			String s2 = in.readLine();
			int register1 = convert(s1);
			int register2 = convert(s2);
//			System.out.println(register1);
//			System.out.println(register2);
			for (int i = 0; i < 3; i++) {
				char command = in.readLine().charAt(0);
				switch (command) {
				case 'A':
					register2 = register2 + register1;
					break;
				case 'R':
					register2 = register2 / 4;
					break;
				case 'L':
					register2 = register2 * 4;
					break;
				}
//				System.out.println(register2);
			}
			int answer = convert(in.readLine());
//			System.out.println(answer);
			if (register2 == answer) {
				out.println("YES");
			} else {
				out.println("NO");
			}
		}
		out.println("END OF OUTPUT");
		in.close();
		out.close();
	}
}
