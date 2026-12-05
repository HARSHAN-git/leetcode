//https://www.geeksforgeeks.org/dsa/count-natural-numbers-whose-permutation-greater-number/
//this question is the defenition of biggest question with easiest solution
//you take each number from 1 to n ,and return the count of numbers which does not have a lowwer form of permutaion
//for eg: numbers like 1,12,78 does not have a lower form of permutation
// but numbers like 21,87 have lower form of permutation like 12,78 so just count these numbers from 1 to n and return
public class rough {
    public static void main(String[] args) {
        int n=100;
        System.out.println(fun(n));
    }
    public static int fun(int n){
        int ans=0;
        for(int i=1;i<=n;i++){
            String s=Integer.toString(i);
            boolean possible=false; //is it possible to form a smaller number
            for(int j=0;j<s.length()-1;j++){
                int curr=s.charAt(j)-'0';
                int next=s.charAt(j+1)-'0';
                if(next<curr){  //for eg:10 where 0>1 (curr:1,next:0)
                    possible=true;
                    break;
                }
            }
            if(possible==false) ans++;
        }
        return ans;
    }
}
