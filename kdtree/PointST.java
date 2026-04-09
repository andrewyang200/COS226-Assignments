import edu.princeton.cs.algs4.Point2D;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.RectHV;
import edu.princeton.cs.algs4.RedBlackBST;
import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;

public class PointST<Value> {

    // initializes an empty symbol table of points
    private RedBlackBST<Point2D, Value> st;

    // construct an empty symbol table of points
    public PointST() {
        st = new RedBlackBST<Point2D, Value>();
    }

    // is the symbol table empty?
    public boolean isEmpty() {
        return st.isEmpty();
    }

    // number of points
    public int size() {
        return st.size();
    }

    // associate the value val with point p
    public void put(Point2D p, Value val) {
        if (p == null || val == null) {
            throw new IllegalArgumentException("");
        }
        st.put(p, val);
    }

    // value associated with point p
    public Value get(Point2D p) {
        if (p == null) {
            throw new IllegalArgumentException("");
        }
        return st.get(p);
    }

    // does the symbol table contain point p?
    public boolean contains(Point2D p) {
        if (p == null) {
            throw new IllegalArgumentException("");
        }
        return st.contains(p);
    }

    // all points in the symbol table
    public Iterable<Point2D> points() {
        return st.keys();
    }

    // all points that are inside the rectangle (or on the boundary)
    public Iterable<Point2D> range(RectHV rect) {
        if (rect == null) {
            throw new IllegalArgumentException("");
        }

        Queue<Point2D> result = new Queue<Point2D>();

        for (Point2D key : st.keys()) {
            if (rect.contains(key)) {
                result.enqueue(key);
            }
        }

        return result;

    }

    // a nearest neighbor of point p; null if the symbol table is empty
    public Point2D nearest(Point2D p) {
        if (p == null) {
            throw new IllegalArgumentException("");
        }
        if (isEmpty()) return null;

        Point2D closest = st.min();
        double distance = p.distanceSquaredTo(closest);

        for (Point2D key : st.keys()) {
            if (p.distanceSquaredTo(key) < distance) {
                distance = p.distanceSquaredTo(key);
                closest = key;
            }
        }

        return closest;
    }

    // unit testing (required)
    public static void main(String[] args) {
        PointST<Integer> testing = new PointST<Integer>();

        for (int i = 0; i < 5; i++) {
            Point2D point = new Point2D(StdRandom.uniformDouble(0, 5),
                                        StdRandom.uniformDouble(0, 5));
            testing.put(point, i);
        }

        StdOut.println("Points in PointST:");
        for (Point2D point : testing.points()) {
            StdOut.println(point);
        }

        Point2D samplePoint = new Point2D(0, 0);

        RectHV rect = new RectHV(0, 0, 1, 1);

        StdOut.println();
        StdOut.println("Tests Results: ");
        StdOut.println("Is the BST Empty? = " + testing.isEmpty());
        StdOut.println("Size = " + testing.size());
        StdOut.println("Value for Point = " + testing.get(samplePoint));
        StdOut.println("Contains the Origin? = " + testing.contains(samplePoint));
        StdOut.println("Is in range? = " + testing.range(rect));
        StdOut.println("Nearest to Origin = " + testing.nearest(samplePoint));
    }

}
