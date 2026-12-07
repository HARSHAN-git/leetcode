//https://www.geeksforgeeks.org/problems/-minimum-number-of-coins4426/1
//yup its defenitely an easy question
class Solution {
    public int findMin(int n) {
        int[] arr={10,5,2,1};
        int coins=0;
        for(int i:arr){
            if(n%i==0){
                coins+=n/i;
                break;
            }
            else{
                coins+=n/i;
                n%=i;
            }
        }
        return coins;
    }
}
