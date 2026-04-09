import edu.princeton.cs.algs4.Point2D;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.RectHV;
import edu.princeton.cs.algs4.StdOut;

public class KdTreeST<Value> {
    // represents the root node of the KdTree
    private Node root;

    // inner class of node used to store data for each node in KdTree
    private class Node {
        private Point2D p;     // the point
        private Value val;     // the symbol table maps the point to this value
        private RectHV rect;   // the axis-aligned rectangle corresponding to this node
        private Node lb;       // the left/bottom subtree
        private Node rt;       // the right/top subtree
        private int size;      // total number of points in the symbol table

        // construct a node with Point2D as key and Value as value
        public Node(Point2D p, Value val, int size) {
            this.p = p;
            this.val = val;
            this.size = size;
        }
    }

    // construct an empty symbol table of points
    public KdTreeST() {
    }

    // is the symbol table empty?
    public boolean isEmpty() {
        return size() == 0;
    }

    // number of points
    public int size() {
        return size(root);
    }

    // helper method for size()
    private int size(Node x) {
        if (x == null) return 0;
        return x.size;
    }

    // associate the value val with point p
    public void put(Point2D p, Value val) {
        if (p == null || val == null) throw new IllegalArgumentException("");
        root = put(root, p, val, true);
    }

    // helper method for put()
    private Node put(Node x, Point2D p, Value val, boolean vertical) {
        if (x == null) {
            Node i = new Node(p, val, 1);
            i.rect = new RectHV(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY,
                                Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY);
            return i;
        }

        // compares the x coordinates
        if (vertical) {
            if (p.x() < x.p.x()) {
                x.lb = put(x.lb, p, val, false);
                x.lb.rect = new RectHV(x.rect.xmin(), x.rect.ymin(),
                                       x.p.x(), x.rect.ymax());
            }
            else {
                if (p.equals(x.p)) x.val = val;
                else {
                    x.rt = put(x.rt, p, val, false);
                    x.rt.rect = new RectHV(x.p.x(), x.rect.ymin(),
                                           x.rect.xmax(), x.rect.ymax());
                }
            }
        }
        // compares the y coordinates
        else {
            if (p.y() < x.p.y()) {
                x.lb = put(x.lb, p, val, true);
                x.lb.rect = new RectHV(x.rect.xmin(), x.rect.ymin(),
                                       x.rect.xmax(), x.p.y());
            }
            else {
                if (p.equals(x.p)) x.val = val;
                else {
                    x.rt = put(x.rt, p, val, true);
                    x.rt.rect = new RectHV(x.rect.xmin(), x.p.y(),
                                           x.rect.xmax(), x.rect.ymax());
                }
            }
        }
        x.size = 1 + size(x.lb) + size(x.rt);
        return x;
    }

    // value associated with point p
    public Value get(Point2D p) {
        if (p == null) throw new IllegalArgumentException("");
        return get(root, p, true);
    }

    // helper method for get()
    private Value get(Node x, Point2D p, boolean vertical) {
        if (x == null) return null;
        // compares the x coordinates
        if (vertical) {
            if (p.x() < x.p.x()) return get(x.lb, p, false);
            else {
                if (p.equals(x.p)) return x.val;
                else return get(x.rt, p, false);
            }
        }
        // compares the y coordinates
        else {
            if (p.y() < x.p.y()) return get(x.lb, p, true);
            else {
                if (p.equals(x.p)) return x.val;
                else return get(x.rt, p, true);
            }
        }
    }

    // does the symbol table contain point p?
    public boolean contains(Point2D p) {
        if (p == null) throw new IllegalArgumentException("");
        return get(p) != null;
    }

    // all points in the symbol table
    public Iterable<Point2D> points() {
        Queue<Point2D> queue = new Queue<Point2D>();
        levelOrder(root, queue);
        return queue;
    }

    // taken from BST lecture, slide 21
    // helper method for level order traversal to store all points in an iterable
    private void levelOrder(Node x, Queue<Point2D> queue) {
        // helper queue to store points along the traversal
        Queue<Node> helper = new Queue<Node>();
        helper.enqueue(x);
        while (!helper.isEmpty()) {
            Node node = helper.dequeue();
            if (node != null) {
                // enqueues the deleted point to the queue
                queue.enqueue(node.p);
                helper.enqueue(node.lb);
                helper.enqueue(node.rt);
            }
        }
    }

    // used for testing; returns the rect bounds of each node as an iterable
    private Iterable<RectHV> rect() {
        Queue<RectHV> queue = new Queue<RectHV>();
        rectBox(root, queue);
        return queue;
    }

    // helper method for rect()
    private void rectBox(Node x, Queue<RectHV> queue) {
        // helper queue to store points along the traversal
        Queue<Node> helper = new Queue<Node>();
        helper.enqueue(x);
        while (!helper.isEmpty()) {
            Node node = helper.dequeue();
            if (node != null) {
                // enqueues the deleted point to the queue
                queue.enqueue(node.rect);
                helper.enqueue(node.lb);
                helper.enqueue(node.rt);
            }
        }
    }

    // all points that are inside the rectangle (or on the boundary)
    public Iterable<Point2D> range(RectHV rect) {
        if (rect == null) throw new IllegalArgumentException("");
        Queue<Point2D> queue = new Queue<Point2D>();
        range(rect, root, queue);
        return queue;
    }

    // helper method for range()
    private void range(RectHV rect, Node x, Queue<Point2D> queue) {
        if (x == null || !rect.intersects(x.rect)) return;
        if (rect.contains(x.p)) queue.enqueue(x.p);
        range(rect, x.lb, queue);
        range(rect, x.rt, queue);
    }

    // a nearest neighbor of point p; null if the symbol table is empty
    public Point2D nearest(Point2D p) {
        if (p == null) throw new IllegalArgumentException("");
        if (isEmpty()) return null;
        Point2D champ = root.p;
        return nearest(p, champ, root);
    }

    // helper method for nearest()
    private Point2D nearest(Point2D p, Point2D champ, Node x) {

        if (x == null || p.distanceSquaredTo(champ)
                < x.rect.distanceSquaredTo(p)) return champ;

        if (p.distanceSquaredTo(champ) > p.distanceSquaredTo(x.p)) champ = x.p;

        // checks the corner case that the rectangles of both subtrees might
        // contain query point
        if (x.lb != null && x.rt != null &&
                x.lb.rect.contains(p) && x.rect.contains(p)) {
            if (x.lb.p.distanceSquaredTo(p) < x.rt.p.distanceSquaredTo(p)) {
                champ = nearest(p, champ, x.lb);
                champ = nearest(p, champ, x.rt);
            }
            else {
                champ = nearest(p, champ, x.rt);
                champ = nearest(p, champ, x.lb);
            }
        }
        // checks which subtree to recurse first depending on which point is
        // closer to query point
        else if (x.lb != null && x.lb.rect.contains(p)) {
            champ = nearest(p, champ, x.lb);
            champ = nearest(p, champ, x.rt);
        }
        else {
            champ = nearest(p, champ, x.rt);
            champ = nearest(p, champ, x.lb);
        }
        return champ;
    }

    // unit testing (required)
    public static void main(String[] args) {
        KdTreeST<Integer> tree = new KdTreeST<Integer>();

        // tree.put(new Point2D(0.7, 0.2), 1);
        // tree.put(new Point2D(0.5, 0.4), 2);
        // tree.put(new Point2D(0.2, 0.3), 3);
        // tree.put(new Point2D(0.4, 0.7), 4);
        // tree.put(new Point2D(0.9, 0.6), 5);
        // tree.put(new Point2D(0.9, 0.6), 6);

        tree.put(new Point2D(0.1875, 0.8125), 1);
        tree.put(new Point2D(0.0625, 0.3125), 2);
        tree.put(new Point2D(0.5625, 0.5), 3);
        tree.put(new Point2D(0.9375, 1.0), 4);
        tree.put(new Point2D(0.5, 0.6875), 5);
        tree.put(new Point2D(0.75, 0.0625), 1);
        tree.put(new Point2D(0.25, 0.5625), 2);
        tree.put(new Point2D(0.6875, 0.375), 3);
        tree.put(new Point2D(0.8125, 0.25), 4);
        tree.put(new Point2D(1.0, 0.4375), 5);


        StdOut.println("Get point:" + tree.get(new Point2D(0.9, 0.5)));
        StdOut.println("Contains:" + tree.contains(new Point2D(0.9, 0.6)));
        StdOut.println("Size:" + tree.size());
        StdOut.println("Empty:" + tree.isEmpty());

        StdOut.println("Points in KdTreeST:");
        for (Point2D point : tree.points()) {
            StdOut.println(point);
        }

        StdOut.println("Rectangle Bounds:");
        for (RectHV box : tree.rect()) {
            StdOut.println(box);
        }

        StdOut.println("Points in range:");

        RectHV rect = new RectHV(0.2, 0.3, 1.0, 0.5);
        for (Point2D point : tree.range(rect)) {
            StdOut.println(point);
        }

        StdOut.println("Nearest Point:");
        StdOut.println(tree.nearest(new Point2D(0.0, 0.625)));
    }

}
