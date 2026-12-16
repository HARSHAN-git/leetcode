//https://www.geeksforgeeks.org/problems/npr4253/1
//basic sum : P= fact(n)/fact(n-r)
class Solution {
    public long nPr(int n, int r) {
        return fact(n)/fact(n-r);
    }
    public long fact(int num){
        long prod=1;
        while(num>0){
            prod*=num;
            num--;
        }
        return prod;
    }
}