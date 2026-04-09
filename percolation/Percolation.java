import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {

    // stores dimension 'n' of the n x n grid
    private int n;

    // stores information about each site in the n x n grid
    private WeightedQuickUnionUF object;
    // tracks whether sites of the n x n grid is open
    private boolean[][] grid;

    // keeps track of total number of open sites
    private int numOpen;

    // index of virtual top in the 1D coordinate format
    private int virtualTopIndex;

    // index of virtual bottom in the 1D coordinate format
    private int virtualBottomIndex;

    // creates n-by-n grid, with all sites initially blocked
    public Percolation(int n) {
        if (n <= 0) throw new IllegalArgumentException("");
        this.n = n;
        object = new WeightedQuickUnionUF(n * n + 2);
        grid = new boolean[n][n];
        numOpen = 0;
        virtualTopIndex = n * n;
        virtualBottomIndex = n * n + 1;
    }

    // opens the site (row, col) if it is not open already
    public void open(int row, int col) {
        validateIndices(row, col, this.n);

        if (!grid[row][col]) {
            grid[row][col] = true;

            // checks to see if the site is in the top row. If so, perform union
            // with virtual top
            if (row == 0) {
                object.union(convertTo1D(row, col, this.n), virtualTopIndex);
            }

            // checks to see if the site is in the bottom row. If so, perform
            // union with virtual bottom
            if (row == this.n - 1) {
                object.union(convertTo1D(row, col, this.n), virtualBottomIndex);
            }
            if (row != 0 && isOpen(row - 1, col)) {
                object.union(convertTo1D(row, col, this.n),
                             convertTo1D(row - 1, col, this.n));
            }

            // checks whether to perform union function on neighboring sites
            if (row != this.n - 1 && isOpen(row + 1, col)) {
                object.union(convertTo1D(row, col, this.n),
                             convertTo1D(row + 1, col, this.n));
            }
            if (col != 0 && isOpen(row, col - 1)) {
                object.union(convertTo1D(row, col, this.n),
                             convertTo1D(row, col - 1, this.n));
            }
            if (col != this.n - 1 && isOpen(row, col + 1)) {
                object.union(convertTo1D(row, col, this.n),
                             convertTo1D(row, col + 1, this.n));
            }
            numOpen++;
        }

    }

    // is the site (row, col) open?
    public boolean isOpen(int row, int col) {
        validateIndices(row, col, this.n);
        return grid[row][col];

    }

    // is the site (row, col) full?
    public boolean isFull(int row, int col) {
        validateIndices(row, col, this.n);

        if (object.find(convertTo1D(row, col, this.n)) ==
                object.find(virtualTopIndex)) {
            return true;
        }
        return false;

    }

    // returns the number of open sites
    public int numberOfOpenSites() {
        return numOpen;
    }

    // does the system percolate?
    public boolean percolates() {
        if (object.find(virtualTopIndex) == object.find(virtualBottomIndex)) {
            return true;
        }
        return false;
    }

    // helper method to check whether indices falls in correct bounds on grid
    private static void validateIndices(int row, int col, int n) {
        if ((row < 0 || row > n - 1) || (col < 0 || col > n - 1)) {
            throw new IllegalArgumentException("");
        }

    }

    // convert 2d coordinates of the n x n grid to indices
    // of the 1d representation
    private static int convertTo1D(int row, int col, int n) {
        return row * n + col;
    }


    // unit testing (required)
    public static void main(String[] args) {
        Percolation grid = new Percolation(1);
        StdOut.println(grid.isFull(0, 0));
        StdOut.println(grid.isOpen(0, 0));
        StdOut.println(grid.percolates());

        grid.open(0, 0);
        StdOut.println(grid.isFull(0, 0));
        StdOut.println(grid.isOpen(0, 0));
        StdOut.println(grid.percolates());

        StdOut.println(grid.numberOfOpenSites());

    }
}
