import java.io.IOException;
import java.util.Scanner;

/**
 * UVa Problem 190 - Circle Through Three Points
 * https://onlinejudge.org/external/1/190.pdf
 * 
 * Let the three points be P, Q and R. Calculate the gradient of PQ and PR.
 * Lines that are perpendicular to PQ (L1) and PR (L2) will intersect at a point
 * S which is also on the circle. The gradient of a perpendicular line is -1 *
 * gradient of original line. Using (yS - yA) = m(xS - xA) for substituting the
 * two points R and Q for A, subtract 2nd equation from first to calculate S_x.
 * Substitute again to find S_y. PS is a diameter of the circle. C is the
 * midpoint of PS. radius can now be calculated from d(CS) after Pythagoras.
 * </p>
 * Equation of circle in x^2 + y^2 + 2gx + 2fy + c = 0 form is: </br>
 * (x - xP)(x - xS) + (y - yP)(y-yS) = 0
 * </p>
 * Equation of circle in (x - h)^2 + (y - k)^2 = r^2 form is:</br>
 * (x - xC)^2 + (y - yC)^2 = r^2
 * </p>
 * An issue exists when gradient of PR or PQ = infinity (xP = xR, xP = xQ) or
 * gradient of PR or PQ = 0 (yP = yR or yP = yQ). Rotate points to prevent but
 * when xP = xQ and yP = yR OR xP = xR and yP = yQ, rotation of he points will
 * not work. This must be handled as a special case. The diameter will be the
 * segment QR.
 */
public class P00190 {
//public class Main {

	public static void main(String[] args) throws IOException {

		new P00190().run();
//		new Main().run();
	}

	private void run() throws IOException {

		Scanner in = new Scanner(System.in);

		double xP, yP, xQ, yQ, xR, yR, xS, yS, xC, yC, mPQ, mPR, mL1, mL2, r, c, d, e, tmp;
		while (in.hasNextDouble()) {
			xP = in.nextDouble();
			yP = in.nextDouble();
			xQ = in.nextDouble();
			yQ = in.nextDouble();
			xR = in.nextDouble();
			yR = in.nextDouble();

			// handle right angle triangle
			if (xP == xQ && yP == yR || xP == xR && yP == yQ) {
				// diam is RQ
				xP = xR;
				xS = xQ;
				xC = (xP + xS) / 2.0;
				yP = yR;
				yS = yQ;
				yC = (yP + yS) / 2.0;
			} else if (xP == xQ && yQ == yR || xQ == xR && yQ == yP) {
				// diam is RP
				xS = xR;
				xC = (xP + xS) / 2.0;
				yS = yR;
				yC = (yP + yS) / 2.0;
			} else if (xR == xP && yR == yQ || xR == xQ && yR == yP) {
				// diam is PQ
				xS = xQ;
				xC = (xP + xS) / 2.0;
				yS = yQ;
				yC = (yP + yS) / 2.0;
			} else {

				// be careful with 0 and infinity gradients
				// if yP=yQ or xP=xQ, swap P and R
				// if yP=yR or xP=xR, swap P and Q
				if (xP == xQ || yP == yQ) {
					tmp = xP;
					xP = xR;
					xR = tmp;
					tmp = yP;
					yP = yR;
					yR = tmp;
				}
				if (xP == xR || yP == yR) {
					tmp = xP;
					xP = xQ;
					xQ = tmp;
					tmp = yP;
					yP = yQ;
					yQ = tmp;
				}

				mPQ = (yQ - yP) / (xQ - xP);
				mPR = (yR - yP) / (xR - xP);
				mL1 = -1.0 / mPQ;
				mL2 = -1.0 / mPR;
				xS = ((yR - yQ) - (mL2 * xR - mL1 * xQ)) / (mL1 - mL2);
				yS = mL1 * (xS - xQ) + yQ;
				xC = (xP + xS) / 2.0;
				yC = (yP + yS) / 2.0;
			}
			r = Math.sqrt((xP - xC) * (xP - xC) + (yP - yC) * (yP - yC));
			c = -xP - xS;
			d = -yP - yS;
			e = xP * xS + yP * yS;

			if (Math.abs(xC) < 1e-6) {
				System.out.print("x^2 + ");
			} else {
				System.out.printf("(x %c %.3f)^2 + ", xC > 0.0 ? '-' : '+', xC < 0.0 ? -xC : xC);
			}
			if (Math.abs(yC) < 1e-6) {
				System.out.print("y^2 ");
			} else {
				System.out.printf("(y %c %.3f)^2 ", yC > 0.0 ? '-' : '+', yC < 0.0 ? -yC : yC);
			}
			System.out.printf("= %.3f^2%n", r);
			System.out.print("x^2 + y^2 ");
			if (Math.abs(c) > 1e-6) {
				System.out.printf("%c %.3fx ", c < 0.0 ? '-' : '+', c < 0.0 ? -c : c);
			}
			if (Math.abs(d) > 1e-6) {
				System.out.printf("%c %.3fy ", d < 0.0 ? '-' : '+', d < 0.0 ? -d : d);
			}
			if (Math.abs(e) < 1e-9) {
				System.out.printf("- 0.000 ");
			} else {
				System.out.printf("%c %.3f ", e < 0.0 ? '-' : '+', e < 0.0 ? -e : e);
			}
			System.out.printf("= 0%n%n");
		}
		in.close();
	}
}
