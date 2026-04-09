Programming Assignment 5: K-d Trees


/* *****************************************************************************
 *  Describe the Node data type you used to implement the
 *  2d-tree data structure.
 **************************************************************************** */
The node data type consisted of the point/key for each node in the tree, its
corresponding value, the bounded rectangular region in which the point lies in,
left/bottom and right/top subtree, and a variable keeping track of the size tree
rooted at the corresponding node. The purpose of the rectangle is to ensure more
efficient implementation of range() and nearest().


/* *****************************************************************************
 *  Describe your method for range search in a k-d tree.
 **************************************************************************** */
The method is a recursive method. The base cases are whether the current node is
null and whether the rectangle of the current node intersects the query rectangle.
If the current node is null, the recursion would stop. If the two rectangles do
not intersect, the recursion would stop. This is because there is no need to
continuesearching the subtree in which the corresponding node rectangle does not
intersect thequery rectangle as we know the points won't be contained in the
query rectangle as well. Therefore, we can safely prune off that subtree.
Afterward, we then check to see if the point corresponding to the node is contained
in the rectangle. If so, we add it to the queue. We then recursively call the
left and right subtree.


/* *****************************************************************************
 *  Describe your method for nearest neighbor search in a k-d tree.
 **************************************************************************** */
Nearest is a recursive method. The base cases are whether the current node of
traversal is null. If so, it returns the curent champ. Additionally, we also
return the champ is the current bounding rectangle of the node is greater than
the champ. Afterward, we compare the point in the node to the query point and see
if that distance is less than the distance between the champ and the query point.
If so, we update the champ to the current point in the node. For the recursive
call, I first check the edge case that the both subtrees rectangle might contain
the query point. If that is the case, I determine which subtree's point is closer
and recursively call that subtree first and then the other subtree. Else, If the
left subtree rectangle contains the query point, then I know that point in the
left subtree is closer. So I recursively call the left subtree first then the right.
Otherwise, I know the point in the right subtree is closer, so I would call the
right subtree first and then the left.


/* *****************************************************************************
 *  How many nearest-neighbor calculations can your PointST implementation
 *  perform per second for input1M.txt (1 million points), where the query
 *  points are random points in the unit square?
 *
 *  Fill in the table below, rounding each value to use one digit after
 *  the decimal point. Use at least 1 second of CPU time. Do not use -Xint.
 *  (Do not count the time to read the points or to build the 2d-tree.)
 *
 *  Repeat the same question but with your KdTreeST implementation.
 *
 **************************************************************************** */


                 # calls to         /   CPU time     =   # calls to nearest()
                 client nearest()       (seconds)        per second
                ------------------------------------------------------
PointST:        1000000 / 14.919 = 67028.621

KdTreeST:       100 /4.563 = 21.91

Note: more calls per second indicates better performance.


/* *****************************************************************************
 *  Known bugs / limitations.
 **************************************************************************** */
There are no known bugs / limitations.


/* *****************************************************************************
 *  Describe any serious problems you encountered.
 **************************************************************************** */
My partner dropped the class midway during the assignment. Therefore, even though
we both started working on it, I completed the assignment on my own after he
dropped.



/* *****************************************************************************
 *  List any other comments here. Feel free to provide any feedback
 *  on  how helpful the class meeting was and on how much you learned
 * from doing the assignment, and whether you enjoyed doing it.
 **************************************************************************** */
