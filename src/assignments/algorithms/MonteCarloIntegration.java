package assignments.algorithms;

/**
 * MonteCarloIntegration: named after a city with a famous casino (so lots of
 *  random numbers...). An algorithm used in advanced areas of scientific computing
 *  to calculate multi-dimensional integrals. 
 */
public class MonteCarloIntegration {
    /**
     * Any Multi-Variable function in the form z = f(x, y)
     * for example; z = f(x, y) = e^(xy) + sqrt(1 - x^2 - y^2)
     * 
     * @param x the x value
     * @param y the y value
     * @return the area under the region
     */
    public static double Integration(double x, double y) {
        return Math.exp(x * y) + Math.sqrt(1.0 - (x * Math.exp(2)) * (y * Math.exp(2)));
    }

    /**
     * Any Single-Variable function in the form y = f(x)
     *
     * @param x the x-coordinate
     * @param assignmentNumber the assignment number
     * @return the area under the curve
     */
    public static double Integration(double x, int assignmentNumber) {
        switch (assignmentNumber) {
            case 1:
                // bounds -1 to 1
                return Math.sqrt(1.0 - (x * x));
            case 2:
                // bounds 0 to 10
                return Math.pow(2.0, x);
            case 3:
                // bounds 0 to pi / 3
                return Math.sin(x * x) * Math.cos((x * x * x) / 2.0);
            case 4:
                // bounds 1 to 100
                double log2x = Math.log(x) / Math.log(2.0);
                return Math.pow(x, Math.sin(log2x));
            default:
                return 0.0;
        }
    }

    /**
     * Using random points to estimate the double integral
     * 
     * @param xSmall lower bound of x
     * @param xBig upper bound of x
     * @param ySmall lower bound of y
     * @param yBig upper bound of y
     * @param N number of random points I want
     * @return the volume under the curve
     */
    public static double MonteCarloIntegral(double xSmall, double xBig, double ySmall, double yBig, int N) {
        double AreaOfIntegration = (xBig - xSmall) * (yBig - ySmall);
        double sum = 0.0;

        for (int i = 0; i < N; i ++) {
            double x = xSmall + (xBig - xSmall) * Math.random();
            double y = ySmall + (yBig - ySmall) * Math.random();

            if (((x * Math.exp(2)) + (y * Math.exp(2))) <= 1.0) sum += Integration(x, y);
        }

        return AreaOfIntegration * (sum / N);
    }

     /**
     * Using random points to estimate the single integral
     *
     * @param xSmall lower bound of x
     * @param xBig upper bound of x
     * @param N number of random points I want
     * @param assignmentNumber the assignment number
     * @return the area under the curve
     */
    public static double MonteCarloIntegral(double xSmall, double xBig, int N, int assignmentNumber) {
        double deltaX = (xBig - xSmall);
        double sum = 0.0;

        for (int i = 0; i < N; i++) {
            double x = xSmall + (xBig - xSmall) * Math.random();
            sum += Integration(x, assignmentNumber);
        }

        return deltaX * (sum / N);
    }

    /**
     * Run validation tests
     * @param args command line args
     */
    public static void main(String[] args) {
        System.out.println("Integral of the function using Monte Carlo Integration is " +
         MonteCarloIntegral(0, 1, 0, 1, 10000000));

        System.out.println("1. " + MonteCarloIntegral(-1.0, 1, 10000000, 1));
        System.out.println("2. " + MonteCarloIntegral(0, 10, 10000000, 2));
        System.out.println("3. " + MonteCarloIntegral(0, Math.PI / 3.0, 10000000, 3));
        System.out.println("4. " + MonteCarloIntegral(1, 100, 10000000, 4));
    }
}