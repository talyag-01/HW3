package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;
	private int degree;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[1];
		this.coefficients[0] = 0.0;
		this.degree = 0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		int i = coefficients.length - 1;
		while (i > 0 && coefficients[i] == 0 ) {
			i--;
		}
		this.degree = i; 
		this.coefficients = new double[i + 1];
		for (int j = 0; j <= i; j++) {
			this.coefficients[j] = coefficients[j];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return this.degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n > this.degree) {
			return 0.0;
		}
		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n > this.degree) {
				if (c == 0) {
					return;
			}
			double[] newCoefficients = new double[n + 1];
			for (int i = 0; i <= this.degree; i++) {
				newCoefficients[i] = this.coefficients[i];
			}
			newCoefficients[n] = c;
			this.coefficients = newCoefficients;
			this.degree = n;
		}	
		else {
			this.coefficients[n] = c;
			if (n == this.degree && c == 0) {
				while (this.degree > 0 && this.coefficients[this.degree] == 0) {
					this.degree--;
				}
			}
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		double[] sumCoefficients = new double[Math.max(this.degree, polynomial.degree) + 1];
		for (int i = 0; i < sumCoefficients.length; i++) {
			sumCoefficients[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(sumCoefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if (a == 0) {
			return new Polynomial();
		}
		double[] newCoefficients = new double[this.degree + 1];
		for (int i = 0; i <= this.degree; i++) {
			newCoefficients[i] = this.coefficients[i] * a;
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		 double res = 0.0;
		 for (int i = 0; i <= this.degree; i++) {
			 res += this.coefficients[i] * Math.pow(x, i);
		 }
		return res;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.degree == 0) {
			return new Polynomial();
		}
		double[] derivativeCoefficients = new double[this.degree];
		for (int i = 1; i <= this.degree; i++) {
			derivativeCoefficients[i - 1] = i * this.coefficients[i];
		}
		return new Polynomial(derivativeCoefficients);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivative = this.getFirstDerivation();
		Polynomial secondDerivative = firstDerivative.getFirstDerivation();
		if (firstDerivative.computePolynomial(x) == 0 && secondDerivative.computePolynomial(x) != 0) {
			return true;
		}
		return false;
	}
}
