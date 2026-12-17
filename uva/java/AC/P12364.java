import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * UVa Problem 12364</br>
 * In Braille</br>
 * Translate to and from Braille numbers
 */
public class P12364 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		int D = Integer.parseInt(in.readLine());
		while (D != 0) {
			String translationType = in.readLine();
			if (translationType.equals("S")) {
				String digits = in.readLine();
				StringBuffer line1 = new StringBuffer();
				StringBuffer line2 = new StringBuffer();
				StringBuffer line3 = new StringBuffer();
				for (int d = 0; d < D; d++) {
					switch (digits.charAt(d)) {
					case '0':
						line1.append(".* ");
						line2.append("** ");
						line3.append(".. ");
						break;
					case '1':
						line1.append("*. ");
						line2.append(".. ");
						line3.append(".. ");
						break;
					case '2':
						line1.append("*. ");
						line2.append("*. ");
						line3.append(".. ");
						break;
					case '3':
						line1.append("** ");
						line2.append(".. ");
						line3.append(".. ");
						break;
					case '4':
						line1.append("** ");
						line2.append(".* ");
						line3.append(".. ");
						break;
					case '5':
						line1.append("*. ");
						line2.append(".* ");
						line3.append(".. ");
						break;
					case '6':
						line1.append("** ");
						line2.append("*. ");
						line3.append(".. ");
						break;
					case '7':
						line1.append("** ");
						line2.append("** ");
						line3.append(".. ");
						break;
					case '8':
						line1.append("*. ");
						line2.append("** ");
						line3.append(".. ");
						break;
					case '9':
						line1.append(".* ");
						line2.append("*. ");
						line3.append(".. ");
						break;
					}
				}
				System.out.println(new String(line1).trim());
				System.out.println(new String(line2).trim());
				System.out.println(new String(line3).trim());
			} else {
				String[] tokens1 = in.readLine().split(" ");
				String[] tokens2 = in.readLine().split(" ");
				in.readLine();
				for (int d = 0; d < D; d++) {
					// 9 and 0
					if (tokens1[d].charAt(0) == '.') {
						if (tokens2[d].charAt(1) == '.') {
							System.out.print(9);
						} else {
							System.out.print(0);
						}
					} else { // top left is * ==> 1 to 8
						// 1, 2, 5 and 8
						if (tokens1[d].charAt(1) == '.') {
							if (tokens2[d].charAt(0) == '.') { // 1 and 5
								if (tokens2[d].charAt(1) == '.') { // 1
									System.out.print(1);
								} else { // 5
									System.out.print(5);
								}
							} else { // 2 and 8
								if (tokens2[d].charAt(1) == '.') { // 2
									System.out.print(2);
								} else { // 8
									System.out.print(8);
								}
							}
						} else { // top right is * ==> 3, 4, 6, 7
							if (tokens2[d].charAt(0) == '.') { // 3 and 4
								if (tokens2[d].charAt(1) == '.') { // 3
									System.out.print(3);
								} else { // 4
									System.out.print(4);
								}
							} else { // 6 and 7
								if (tokens2[d].charAt(1) == '.') { // 6
									System.out.print(6);
								} else { // 7
									System.out.print(7);
								}
							}
						}
					}
				}
				System.out.println();
			}
			// get next
			D = Integer.parseInt(in.readLine());
		}
		in.close();
	}

}
