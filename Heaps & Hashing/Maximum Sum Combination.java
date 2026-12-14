//https://www.geeksforgeeks.org/problems/maximum-sum-combination/1
/*
a[] = [1, 4, 2, 3], b[] = [2, 5, 1, 6], k = 3
sorted: a=[1,2,3,4] ,b=[1,2,5,6] 
initially 
i=n-1=3 (a pointer)
j=m-1=3 (b pointer)

we do 
-a[i]+b[j]  = 4+6=10 -> res=[10,] , combinations set =["3,3"]
-a[i-1]+b[j]= 3+6=9  -> res=[10,9,],set =["3,3","2,3"]
-a[i]+b[j-1]= 4+5=9  -> res=[10,9,9],set =["3,3","2,3","3,2"]

since, res.size()==k (3==3)
return res = [10,9,9] which is our answer
//note the comination must not be repeated
*/
import java.util.*;
class Pair {
    int sum;
    int i;
    int j;
    Pair(int sum, int i, int j) {
        this.sum = sum;
        this.i = i;
        this.j = j;
    }
}

class Solution {
    public ArrayList<Integer> topKSumPairs(int[] a, int[] b, int k) {
        int n = a.length;

        // Sort both arrays in ascending order
        Arrays.sort(a);
        Arrays.sort(b);

        ArrayList<Integer> res = new ArrayList<>();

        // Max Heap based on sum
        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (x, y) -> Integer.compare(y.sum, x.sum)
        );
        
        // Prevent visiting the same index pair twice
        HashSet<String> visited = new HashSet<>();

        // Start with the largest possible combination
        pq.add(new Pair(a[n-1] + b[n-1], n-1, n-1));
        visited.add((n-1) + "," + (n-1));

        while (res.size() < k && !pq.isEmpty()) {
            // Extract maximum sum
            Pair curr = pq.poll();

            res.add(curr.sum);

            int i = curr.i;
            int j = curr.j;
            
            //we have two choices either decrement a pointer or b pointer 
            // Explore neighbour (i-1, j)
            if (i-1 >= 0) {
                String key = (i-1) + "," + j;

                if (!visited.contains(key)) {
                    pq.add(new Pair(a[i-1] + b[j], i-1, j));
                    visited.add(key);
                }
            }

            // Explore neighbour (i, j-1)
            if (j-1 >= 0) {
                String key = i + "," + (j-1);

                if (!visited.contains(key)) {
                    pq.add(new Pair(a[i] + b[j-1], i, j-1));
                    visited.add(key);
                }
            }
        }

        return res;
    }
}