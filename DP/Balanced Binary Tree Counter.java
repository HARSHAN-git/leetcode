//https://www.geeksforgeeks.org/problems/bbt-counter4914/1
//enjoy learning beautiful dp formulas
/*
Step 1: Understand what we're calculating
Let:

dp[h] = Number of distinct balanced binary trees of height exactly h.

We know:
- Height 0 → Empty tree.
- Height 1 → Single node.
- Height 2 → 3 possible trees.
- Height 3 → 15 possible trees.
Our goal is to calculate dp[h].
Step 2: Think about the root
Imagine we want to construct a balanced binary tree of height h.

Every binary tree has:
- A root.
- A left subtree.
- A right subtree.
Now comes the important observation.

For the entire tree to have height h, at least one of its subtrees must have height h-1.

Why?

Because:

height = 1 + max(leftHeight, rightHeight)

And because the tree is balanced, the difference between the subtree heights cannot exceed 1.

Therefore, we have exactly THREE possibilities.
Step 3: Identify the three possibilities
Suppose we're constructing a tree of height h.

Case 1: Both subtrees have height h-1.
         Root
        /    \
      h-1    h-1

Number of possibilities:

dp[h-1] * dp[h-1]

Why multiplication?

Because every possible left subtree can be paired with every possible right subtree.

Case 2: Left subtree has height h-1, right has height h-2.
         Root
        /    \
      h-1    h-2

Number of possibilities:

dp[h-1] * dp[h-2]

Case 3: Left subtree has height h-2, right has height h-1.
         Root
        /    \
      h-2    h-1

Number of possibilities:

dp[h-2] * dp[h-1]

Notice that cases 2 and 3 are different because swapping the left and right subtrees creates a different binary tree.
Step 4: Combine everything
Since these three cases are mutually exclusive, we ADD them.

Our recurrence becomes:
dp[h] = dp[h-1]^2 + 2(dp[h-1]\times dp[h-2])

That's it!
Step 5: Base cases
We already know:
dp[0] = 1; // Empty tree
dp[1] = 1; // Single node

Let's verify.

For height 2:

dp[2] = 1*1 + 2*(1*1) = 3

For height 3:

dp[3] = 3*3 + 2*(3*1) = 15

Matches the examples!
*/
class Solution {
    public int countBT(int h) {
        //create the dp
        long[] dp=new long[h+1]; 
        //The answer can become enormous, so int multiplication will overflow
        long mod=1_000_000_007;
        //mode for each multiplication and the whole expression too
        
        //base cases
        //we know the heights for 0 and 1 lets use that
        dp[0]=1; //which is already 0
        dp[1]=1;
        //now to test your memory,do you remeber the formula?
        //if yes then proceed or
        //slam your head util you derive the forumla out of thin air
        for(int i=2;i<=h;i++){ //for each height
            dp[i]=((dp[i-1]*dp[i-1])%mod+2*(dp[i-1]*dp[i-2])%mod)%mod;
        }
        return (int)dp[h];
    }
}
