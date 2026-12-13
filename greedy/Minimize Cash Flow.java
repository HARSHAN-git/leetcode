//https://www.geeksforgeeks.org/problems/minimize-cash-flow/1
/*
Balance[i] = MoneyReceived[i] - MoneyPaid[i]
- Negative balance → This person owes money.
- Positive balance → This person should receive money.
- Zero balance → This person is already settled.
*/
class Solution {
    public int[][] minCashFlow(int[][] transaction) {
        int n=transaction.length;
        //lets create the balance arr
        int[] balance=new int[n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                balance[i]-=transaction[i][j]; //he needs to give money
                balance[i]+=transaction[j][i]; //someone owes him money
            }
        }
        
        //pointers to who is giving and taking money
        int debtor=0;
        int creditor=0; 
        //arr to store the final result
        int[][] res=new int[n][n];
        //lets balance the net balance 
        while(true){
            //lets find debator who owes someone money
            //if its 0 or positive then they are neutral or creditors so skip them
            while(debtor<n && balance[debtor]>=0){
                debtor++; 
            }
            //same for creditor
            while(creditor<n && balance[creditor]<=0){
                creditor++;
            }
            //if any one of them not present then no transactoin baby
            if(debtor==n || creditor==n){
                break;
            }
            //the debator can only give what he has if we has low amount than creditor
            //the debator can give all the amount to the creditor if he has more money than him
            //for eg: [-100,-100,200] -> A and B owes money while C gotta recieve 200
            int amount=Math.min(-balance[debtor],balance[creditor]);
            // Debtor pays creditor
            res[debtor][creditor] = amount;
            
            //now lets do the transaction baby
            balance[debtor]+=amount;
            balance[creditor]-=amount;
        }
        return res;
    }
}