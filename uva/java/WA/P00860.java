import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map.Entry;

/**
 * UVa Problem 00860</br>
 * Entropy Text Analyzer</br>
 * Calculate entropy of a passage of text from given formulas. Just on the lower
 * case words. This is currently WA. Cannot see why. C++ code that does exactly
 * the same is AC.
 */
public class P00860 {
//public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String line = in.readLine();
		while (!line.contains("****END_OF_INPUT****")) {
			StringBuffer input = new StringBuffer();
			while (!line.contains("****END_OF_TEXT****")) {
				input.append(line).append(" ");
				line = in.readLine();
			}
			String text = new String(input);
			text = text.replaceAll("[,.:;!?\"\t()]", " ");
			text = text.toLowerCase();

			// process text
			StringBuffer word = new StringBuffer();
			HashMap<String, Integer> words = new HashMap<String, Integer>();
			int wordCount = 0;
			for (int i = 0; i < text.length(); i++) {
				char ch = text.charAt(i);
				if (ch == ' ') {
					if (word.length() > 0) {
						String current = new String(word);
						wordCount++;
						if (words.containsKey(current)) {
							words.replace(current, words.get(current) + 1);
						} else {
							words.put(current, 1);
						}
						word = new StringBuffer();
					}
				} else {
					word.append(ch);
				}
			}

			// calculate entropy
			double entropy = 0.0;

			for (Entry<String, Integer> e : words.entrySet()) {
				entropy += e.getValue() * (Math.log10(wordCount) - Math.log10(e.getValue()));
			}
			entropy = entropy / wordCount;
			double entropyRel = entropy * 100.0 / Math.log10(wordCount);
			System.out.printf("%d %.1f %.0f%n", wordCount, entropy, entropyRel);
			line = in.readLine();
		}
		in.close();
	}
}
