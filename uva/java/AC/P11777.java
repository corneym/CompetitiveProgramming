import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

/**
 * UVa Problem 11777</br>
 * Automate the Grades
 * 
 * @author corneym - 16/7/2014
 * 
 */
public class P11777 {
   // public class Main {

   public static void main(String[] args) throws IOException {
      BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
      PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

      int T = Integer.parseInt(in.readLine());
      for (int t = 1; t <= T; t++) {
         String[] tokens = in.readLine().split(" ");
         int total = Integer.parseInt(tokens[0]) + Integer.parseInt(tokens[1]) + Integer.parseInt(tokens[2]) + Integer.parseInt(tokens[3]);
         int a = Integer.parseInt(tokens[4]);
         int b = Integer.parseInt(tokens[5]);
         int c = Integer.parseInt(tokens[6]);
         total += total + a + b + c - Math.min(a, Math.min(b, c));
         if (total >= 180) {
            out.printf("Case %d: A%n", t);
         } else if (total >= 160) {
            out.printf("Case %d: B%n", t);
         } else if (total >= 140) {
            out.printf("Case %d: C%n", t);
         } else if (total >= 120) {
            out.printf("Case %d: D%n", t);
         } else {
            out.printf("Case %d: F%n", t);
         }
      }
      out.close();
   }
}
