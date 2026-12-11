//https://www.geeksforgeeks.org/problems/smallest-number5829/1
/*
for eg: s=9 , d=2
18 is the 2 digit number which gives sum 9
"_ _ _" <- our char array 
s=s-1=9-1=8
iteration(2):
1)min(9,8) -> " _ 9" ,s=19-9=10
2)min(9,10) -> " 9 9" ,s=10-9=1
*/
class Solution {
    public String smallestNumber(int s, int d) {
        // Impossible if sum is less than 1 or exceeds max possible sum (9 * d)
        if (s < 1 || s > 9 * d) {
            return "-1";
        }
        char[] c=new char[d]; //we will store the digit here
        // Reserve 1 for the most significant (first) digit
        s -= 1; 
        for(int i=d-1;i>0;i--){
            int num=Math.min(9,s); //atleast 1 should be remained in for the first digit
            c[i]=(char)('0'+num);
            s-=num;
        }
        // Put the remaining sum + the reserved 1 into the first position
        c[0] = (char) (s + 1 + '0'); //if not put '0',it will convert into ASCII
        return new String(c);
    }
}