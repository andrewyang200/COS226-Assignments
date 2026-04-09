/* *****************************************************************************
 *  Operating system: MacOS Monterey version 12.6.8
 *  [ examples are "OS X Ventura 13.5", "Windows 11", and "Ubuntu 22.04" ]
 *
 *  Compiler: Java(TM) SE Runtime Environment (build 15+36-1562)
 *  [ an example is "Temurin 11.0.20" ]
 *
 *  Text editor / IDE: IntelliJ 2023.2
 *  [ an example is "IntelliJ 2023.2" ]
 *
 *  Have you taken (part of) this course before: No
 *  Have you taken (part of) the Coursera course Algorithms, Part I or II: No
 *
 *  Hours to complete assignment (optional): 8
 *
 **************************************************************************** */

Programming Assignment 1: Percolation


/* *****************************************************************************
 *  Describe the data structures (i.e., instance variables) you used to
 *  implement the Percolation API.
 **************************************************************************** */
I used a 2D boolean array to model the nxn grid and WeightedQuickUnionUF to
keep track of what to do for each site that is specified. Additionally, I also
included 4 int variables just to make the code easier to read. They are:
1) n, which stores the dimension of the n x n grid,
2) numOpen, which stores the total number of open sites,
3) virtualTopIndex, which stores the index of virtual top in 1D coordinate
format, and 4) virtualBottomIndex, which stores the index of virtual bottom
in the 1D coordinate format.

/* *****************************************************************************
 *  Briefly describe the algorithms you used to implement each method in
 *  the Percolation API.
 **************************************************************************** */
open(): I first checked whether the site was already open or not. If not, I then
proceeded to open the site by updating the 2D boolean array. I then checked to
see if any of its neighbors are open already, and if so, I used the built-in
union function of the union find data structure to join the two sites together.
isOpen(): by storing whether a site is open or not in a 2d array, I can just
reference the site at that location and return the boolean value stored.
isFull(): I first implemented a private method to convert 2d coordinates into
a 1D array with index references. I then used the find method in the union-find
data structure to check whether the site specified is in the same set as the
virtualTop. If so, I know the site is full.
numberOfOpenSites(): Everytime I open a site using open(), I update the numOpen
instance variable. This allows me to just return that value for this method.
percolates(): The last two indices in the 1D array representation of the 2D
grid stores the virtualTop and virtualBottom respectively. I therefore used the
find method in the union-find data structure to check whether these two indices
were in the same set or not. If so, the grid percolates.

/* *****************************************************************************
 *  First, implement Percolation using QuickFindUF.
 *  What is the largest values of n that PercolationStats can handle in
 *  less than one minute on your computer when performing T = 100 trials?
 *
 *  Fill in the table below to show the values of n that you used and the
 *  corresponding running times. Use at least 5 different values of n.
 **************************************************************************** */

Somewhere around n = 1950.

 T = 100

 n          time (seconds)
--------------------------
1000         13.368
1600         37.268
1800         48.485
1950         58.003
2000         74.870

/* *****************************************************************************
 *  Describe the strategy you used for selecting the values of n.
 **************************************************************************** */
I first chose a random value of 1000 and found the runtime to be 13.368 seconds.
But knowing that the contructor takes theta(n^2) time, I know that if I doubled
n, time will more than double. So I slightly scaled it down a little and used
n = 1600 and foudn the runtime to be 37.268. From there, I continued the process
incrementally until I found the largest n in which it would complete in less
than 1 min.


/* *****************************************************************************
 *  Next, implement Percolation using WeightedQuickUnionUF.
 *  What is the largest values of n that PercolationStats can handle in
 *  less than one minute on your computer when performing T = 100 trials?
 *
 *  Fill in the table below to show the values of n that you used and the
 *  corresponding running
  times. Use at least 5 different values of n.
 **************************************************************************** */

 T = 100

 n          time (seconds)
--------------------------
1000        12.134
1600        38.531
1800        49.424
1900        59.286
1950        63.589


/* *****************************************************************************
 *  Known bugs / limitations.
 **************************************************************************** */
Doesn't handle backwash. Additionally, due to the runtime restritions,
for large values of n, it will take an impractical amount of time to compute.




/* *****************************************************************************
 *  Describe any serious problems you encountered.
 **************************************************************************** */
no



/* *****************************************************************************
 *  List any other comments here. Feel free to provide any feedback
 *  on how much you learned from doing the assignment, and whether
 *  you enjoyed doing it.
 **************************************************************************** */
