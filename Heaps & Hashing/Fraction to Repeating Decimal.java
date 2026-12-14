//https://www.geeksforgeeks.org/problems/a-simple-fraction0921/1
//fun math
/*
1/7=0.142857142857...

The remainders go like this:

1 → 3 → 2 → 6 → 4 → 5 → 1

Once we encounter remainder 1 again, the sequence starts repeating!
That's our key observation and sometimes just 1111... for 1/3 where 0.333 with remainder 1111

The HashMap trick ->

We need to remember:
Have we encountered this remainder before?
If yes, the decimal digits generated since its previous occurrence are repeating
*/
import java.util.*;
class Solution {
    public String calculateFraction(int a, int b) {
        StringBuilder sb=new StringBuilder();
        sb.append(a/b);
        if(a%b==0){
            return sb.toString();
        }
        sb.append('.');
        //hashmap to find the repeating culprit
        Map<Integer,Integer> hm=new HashMap<>(); // decimal val,ind
        int ind=sb.length();
        while(a%b!=0){
            int remainder=a%b;
            //lets convert this god forsaken remainder so we can bring a end to this fortunately
            remainder*=10; //gotta track this
            if(hm.containsKey(remainder)){//culprit found
                return sb.substring(0,hm.get(remainder)) +"("
                +sb.substring(hm.get(remainder),ind) + ")";
            }
            int q=remainder/b;
            sb.append(q);
            a=remainder%b;
            hm.put(remainder,ind);
            ind++;
        }
        return sb.toString();
    }
}