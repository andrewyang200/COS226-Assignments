import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.StdStats;
import edu.princeton.cs.algs4.Stopwatch;

public class PercolationStats {

    // Z* value for 95% confidence interval
    private static final double CONFIDENCE_95 = 1.96;
    // number of trials
    private int numTrials;
    // stores the percolation threshold of each trial
    private double[] results;


    // perform independent trials on an n-by-n grid
    public PercolationStats(int n, int trials) {

        if (n <= 0 || trials <= 0) throw new IllegalArgumentException("");
        numTrials = trials;
        results = new double[trials];

        for (int i = 0; i < trials; i++) {
            int counter = 0;

            Percolation run = new Percolation(n);

            // continues to open sites until grid percolates
            while (!run.percolates()) {
                int row = StdRandom.uniformInt(n);
                int col = StdRandom.uniformInt(n);

                if (!run.isOpen(row, col)) {
                    run.open(row, col);
                    counter++;
                }


            }
            results[i] = (double) counter / (n * n);
        }


    }

    // sample mean of percolation threshold
    public double mean() {
        return StdStats.mean(results);
    }

    // sample standard deviation of percolation threshold
    public double stddev() {
        return StdStats.stddev(results);
    }

    // low endpoint of 95% confidence interval
    public double confidenceLow() {
        return mean() - (CONFIDENCE_95 * stddev() / Math.sqrt(numTrials));
    }

    // high endpoint of 95% confidence interval
    public double confidenceHigh() {
        return mean() + (CONFIDENCE_95 * stddev() / Math.sqrt(numTrials));
    }

    // test client (see below)
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        int trials = Integer.parseInt(args[1]);

        Stopwatch time = new Stopwatch();

        PercolationStats test = new PercolationStats(n, trials);

        StdOut.println("mean() = " + test.mean());
        StdOut.println("stddev() = " + test.stddev());
        StdOut.println("confidenceLow() = " + test.confidenceLow());
        StdOut.println("confidenceHigh() = " + test.confidenceHigh());
        StdOut.println("elapsed time = " + time.elapsedTime());

    }
}
