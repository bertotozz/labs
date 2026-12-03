public class EquationSolver {

  private static final double PRECISION = 1e-7;

  public double solve(double a) {
    double left = 1;
    double right = Math.sqrt(a) + 1;
    while (right - left > PRECISION) {
      double middle = (left + right) / 2;
      if (calculate(middle) < a) {
        left = middle;
      } else {
        right = middle;
      }
    }
    return (left + right) / 2;
  }

  private double calculate(double x) {
    return x * x - x + Math.sqrt(x);
  }
}
