import edu.princeton.cs.algs4.BreadthFirstDirectedPaths;
import edu.princeton.cs.algs4.Digraph;
import edu.princeton.cs.algs4.DirectedCycle;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;

public class ShortestCommonAncestor {

    // creates an instance of a Digraph
    private Digraph graph;

    // constructor takes a rooted DAG as argument
    public ShortestCommonAncestor(Digraph G) {
        if (G == null) throw new IllegalArgumentException("");

        DirectedCycle cycle = new DirectedCycle(G);

        // checks to see if the digraph is a rooted DAG or not
        if (cycle.hasCycle()) throw new IllegalArgumentException("");
        if (!isRooted(G)) throw new IllegalArgumentException("");

        graph = new Digraph(G);
    }

    // helper method to check whether DAG is rooted
    private boolean isRooted(Digraph G) {
        if (G == null) throw new IllegalArgumentException("");
        int counter = 0;
        for (int i = 0; i < G.V(); i++) {
            if (G.outdegree(i) == 0) {
                counter++;
            }
        }
        return counter == 1;

    }

    // length of shortest ancestral path between v and w
    public int length(int v, int w) {
        if (v < 0 || v > graph.V() - 1) throw new IllegalArgumentException("");
        if (w < 0 || w > graph.V() - 1) throw new IllegalArgumentException("");

        BreadthFirstDirectedPaths vBFS = new BreadthFirstDirectedPaths(graph, v);
        BreadthFirstDirectedPaths wBFS = new BreadthFirstDirectedPaths(graph, w);

        int sca = scaHelper(vBFS, wBFS);

        int vLength = vBFS.distTo(sca);
        int wLength = wBFS.distTo(sca);

        return vLength + wLength;
    }

    // a shortest common ancestor of vertices v and w
    public int ancestor(int v, int w) {
        if (v < 0 || v > graph.V() - 1) throw new IllegalArgumentException("");
        if (w < 0 || w > graph.V() - 1) throw new IllegalArgumentException("");

        BreadthFirstDirectedPaths vBFS = new BreadthFirstDirectedPaths(graph, v);
        BreadthFirstDirectedPaths wBFS = new BreadthFirstDirectedPaths(graph, w);

        return scaHelper(vBFS, wBFS);
    }

    // length of shortest ancestral path of vertex subsets A and B
    public int lengthSubset(Iterable<Integer> subsetA, Iterable<Integer> subsetB) {
        if (subsetA == null || subsetB == null) throw new IllegalArgumentException("");
        int counterA = 0;
        int counterB = 0;
        for (Integer i : subsetA) {
            if (i == null) throw new IllegalArgumentException("");
            counterA++;
        }
        for (Integer i : subsetB) {
            if (i == null) throw new IllegalArgumentException("");
            counterB++;
        }
        if (counterA == 0 || counterB == 0) throw new IllegalArgumentException("");

        BreadthFirstDirectedPaths vBFS = new BreadthFirstDirectedPaths(graph, subsetA);
        BreadthFirstDirectedPaths wBFS = new BreadthFirstDirectedPaths(graph, subsetB);

        int sca = scaHelper(vBFS, wBFS);

        int vLength = vBFS.distTo(sca);
        int wLength = wBFS.distTo(sca);

        return vLength + wLength;

    }

    // a shortest common ancestor of vertex subsets A and B
    public int ancestorSubset(Iterable<Integer> subsetA, Iterable<Integer> subsetB) {
        if (subsetA == null || subsetB == null) throw new IllegalArgumentException("");
        int counterA = 0;
        int counterB = 0;
        for (Integer i : subsetA) {
            if (i == null) throw new IllegalArgumentException("");
            counterA++;
        }
        for (Integer i : subsetB) {
            if (i == null) throw new IllegalArgumentException("");
            counterB++;
        }
        if (counterA == 0 || counterB == 0) throw new IllegalArgumentException("");

        BreadthFirstDirectedPaths vBFS = new BreadthFirstDirectedPaths(graph, subsetA);
        BreadthFirstDirectedPaths wBFS = new BreadthFirstDirectedPaths(graph, subsetB);

        return scaHelper(vBFS, wBFS);

    }

    // helper method to return the shortest common ancestor
    private int scaHelper(BreadthFirstDirectedPaths vBFS,
                          BreadthFirstDirectedPaths wBFS) {
        int minDist = Integer.MAX_VALUE;
        int sca = 0;
        for (int i = 0; i < graph.V(); i++) {
            if (vBFS.hasPathTo(i) && wBFS.hasPathTo(i) &&
                    vBFS.distTo(i) + wBFS.distTo(i) < minDist) {
                minDist = vBFS.distTo(i) + wBFS.distTo(i);
                sca = i;
            }
        }
        return sca;
    }

    // unit testing (required)
    public static void main(String[] args) {
        In in = new In(args[0]);
        Digraph G = new Digraph(in);
        ShortestCommonAncestor sca = new ShortestCommonAncestor(G);
        while (!StdIn.isEmpty()) {
            int v = StdIn.readInt();
            int w = StdIn.readInt();
            int length = sca.length(v, w);
            int ancestor = sca.ancestor(v, w);
            StdOut.printf("length = %d, ancestor = %d\n", length, ancestor);
        }

        Queue<Integer> vList = new Queue<>();
        Queue<Integer> wList = new Queue<>();

        vList.enqueue(29495);
        vList.enqueue(46562);
        wList.enqueue(14852);

        int subLength = sca.lengthSubset(vList, wList);
        int subAncestor = sca.ancestorSubset(vList, wList);
        StdOut.printf("length = %d, ancestor = %d\n", subLength, subAncestor);


    }

}
