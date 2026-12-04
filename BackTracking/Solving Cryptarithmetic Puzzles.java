//https://www.geeksforgeeks.org/dsa/solving-cryptarithmetic-puzzles/#expected-approach-using-backtracking-o10-n-time-and-on-space
//it was a fun question to do ,just understand the strategy we used here
/*
eg:
  SEND
+ MORE
--------
 MONEY
--------  
there are three words here send(a),more(b),money(sum)
we gotta assign unique digits to each letter such that their sum equals ,for eg, the output is
a=(7531) + b(0825) = c(08356) -> its one of the possible ways 

Strategy:
step1:if the unique letters combining a,b,sum is greater than 10 then we cant assign unique values to each letter from 0 to 9
step2:you can check this using a freq[122] array cause 'a' is 97 and 'z' is 122 which can be contained in the arr
step3:create a map[122] which maps the digits for each unique letter in s(a+b+sum) ,we can use the int(letter) to mark the position
step4:classic backtrack apprach,start from the s.pos(0) till the end and try different digits from 0 to 9
//note: start from 0 to 9 for every pos not from which digit it was left off,we cant optimize it that way
step5:check if the digit is already assigned to any previous letters (isSafe())
step6:map the digit to the letter and continue for other letters(pos+1)
step7:undo the assignment,so that we can assign a differnt digit to the letter
step8:if we have finished assigning all the letters to unique digits validate it(validate()) and return true or false
*/
import java.util.*;
public class rough {
    public static void main(String[] args){
        String a="send";
        String b="more";
        String sum="money";
        //lets do a initial check
        int[] freq=new int[122];
        for(int i=0;i<a.length();i++){
            char c=a.charAt(i);
            freq[(int)c]=1;
        }
        for(int i=0;i<b.length();i++){
            char c=b.charAt(i);
            freq[(int)c]=1;
        }
        for(int i=0;i<sum.length();i++){
            char c=sum.charAt(i);
            freq[(int)c]=1;
        }
        int count=0;
        for(int i:freq){
            if(i==1){
                count++;
            }
        }
        //if the no of unique values is greater than 10[0 to 9] then we cant assign unique value to all
        if(count>10){
            System.out.print("Not possible");
            return;
        }
        //lets create the unique string
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<freq.length;i++){
            if(freq[i]==1){
                sb.append((char)i);
            }
        }
        int[] map=new int[122]; //digits mapped to the words
        Arrays.fill(map,-1);
        //printing the result if its true
        if(solve(map,a,b,sum,sb.toString(),0)){
            StringBuilder numa=new StringBuilder();
            for(int i=0;i<a.length();i++){
                int digit=map[(int)a.charAt(i)];
                numa.append(Integer.toString(digit));
            }
            StringBuilder numb=new StringBuilder();
            for(int i=0;i<b.length();i++){
                int digit=map[(int)b.charAt(i)];
                numb.append(Integer.toString(digit));
            }
            StringBuilder numsum=new StringBuilder();
            for(int i=0;i<sum.length();i++){
                int digit=map[(int)sum.charAt(i)];
                numsum.append(Integer.toString(digit));
            }
            System.out.println("a: "+numa.toString());
            System.out.println("b: "+numb.toString());
            System.out.println("sum: "+numsum.toString());
        }
        else{
            System.out.print("Not possible");
        }
    }
    public static boolean solve(int[] map,String a,String b,String sum,String s,int pos){
        if(pos==s.length()){
            return validate(map, a, b, sum);
        }
        //lets try to assign a safe digit to the curr position
        for(int i=0;i<10;i++){
            if(isSafe(map,i)){ //if the curr num is not assigned to any other letter than we can use it
                map[(int)s.charAt(pos)]=i; //lets pick this digit
                if(solve(map, a, b, sum, s, pos+1)){
                    return true;
                }
                map[(int)s.charAt(pos)]=-1;//lets undo the pick
            }
        }
        return false;
    }
    public static boolean isSafe(int[] map,int digit){ //this digit should not be maped to any other letters
        for(int i:map){
            if(i==digit) return false;
        }
        return true;
    }
    public static boolean validate(int[] map,String a,String b,String sum){
        //calculate the equvalent numbers first
        int numa=0;
        for(int i=0;i<a.length();i++){
            numa=numa*10+map[(int)a.charAt(i)];
        }
        int numb=0;
        for(int i=0;i<b.length();i++){
            numb=numb*10+map[(int)b.charAt(i)];
        }
        int numsum=0;
        for(int i=0;i<sum.length();i++){
            numsum=numsum*10+map[(int)sum.charAt(i)];
        }
        //check the condition
        if(numa+numb==numsum){
            return true;
        }
        return false;
    }
}
