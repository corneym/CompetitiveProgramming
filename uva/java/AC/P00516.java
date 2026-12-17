import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.StringTokenizer;
import java.util.Vector;

/**
 * UVa 516 Prime Land
 * 
 * @author Malcolm - 4/11/2014 Input is to be summed, then subtract 1, then
 *         describe result as sum of its factors.
 */
public class P00516 {
   // public class Main {

   static boolean[] prime;
   static Vector<BigInteger> primes;
   static int MAX = 32767;

   public static void main(String[] args) throws IOException {
      BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
      PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

      sieve(MAX + 1);
      primes = new Vector<BigInteger>();
      for (int i = 2; i <= MAX; i++) {
         if (prime[i]) {
            primes.add(new BigInteger("" + i));
         }
      }

      String line = null;
      while (!(line = in.readLine()).equals("0")) {
         StringTokenizer st = new StringTokenizer(line);
         BigInteger product = BigInteger.ONE;
         while (st.hasMoreTokens()) {
            product = product.multiply((new BigInteger(st.nextToken())).pow(Integer.parseInt(st.nextToken())));
         }
         product = product.subtract(BigInteger.ONE);

         // divide by primes until 1
         int index = 0;
         int[] powers = new int[primes.size()];
         while (!product.equals(BigInteger.ONE)) {
            while ((product.mod(primes.get(index))).equals(BigInteger.ZERO)) {
               product = product.divide(primes.get(index));
               powers[index]++;
            }
            index++;
         }
         boolean first = true;
         for (int i = powers.length - 1; i >= 0; i--) {
            if (powers[i] > 0) {
               if (!first) {
                  out.print(" ");
               }
               out.printf("%s %d", primes.get(i), powers[i]);
               first = false;
            }
         }
         out.println();
      }

      out.close();
   }

   static void sieve(int N) {
      prime = new boolean[N];
      Arrays.fill(prime, true);
      prime[0] = false;
      prime[1] = false;

      for (int p = 2; p * p < N; p++) {
         if (prime[p]) {

            // cross out multiples of p starting at p * p
            for (int i = p * p; i < N; i += p) {
               prime[i] = false;
            }
         }
      }
   }

}
