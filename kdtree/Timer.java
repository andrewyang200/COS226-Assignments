import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.Point2D;
import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.Stopwatch;

public class Timer {
    public static void main(String[] args) {
        String filename = args[0];
        In in = new In(filename);

        // initialize the two data structures with point from standard input
        PointST<Integer> brute = new PointST<Integer>();
        // KdTreeST<Integer> kdtree = new KdTreeST<Integer>();
        for (int i = 0; !in.isEmpty(); i++) {
            double x = in.readDouble();
            double y = in.readDouble();
            Point2D p = new Point2D(x, y);
            // kdtree.put(p, i);
            brute.put(p, i);

        }

        Stopwatch s = new Stopwatch();


        for (int i = 0; i < 100; i++) {
            double x = StdRandom.uniformDouble();
            double y = StdRandom.uniformDouble();
            Point2D p = new Point2D(x, y);
            brute.nearest(p);
            // kdtree.nearest(p);
        }
        double elapsedTime = s.elapsedTime();
        StdOut.printf("%-20s = %-10f\n", "elapsed time", elapsedTime);

    }
}
