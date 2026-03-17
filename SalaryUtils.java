public class SalaryUtils {

    public static double calculateAnnualSalary(double bound) {
        if (bound < 0)
            throw new IllegalArgumentException("bad");
        return bound * 12;
    }

    public static double calculateTax(double a) {
        if
        (a < 0) throw new IllegalArgumentException("bad");

        if
        (a < 10000) return 0;
        if
        (a <= 30000) return a * 0.1;
        return
                a * 0.2;
    }
    public static double calculateNetSalary(double a)
    {
        return a - calculateTax(a);
       }

    public static double applyRaise(double c, double p) {
        if (c < 0 || p < 0) throw new IllegalArgumentException("bad");
        return c + (c * p / 100);
      }


}