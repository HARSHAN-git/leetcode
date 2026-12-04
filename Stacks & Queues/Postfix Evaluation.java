//https://www.geeksforgeeks.org/problems/evaluation-of-postfix-expression1735/1
//lets create two stacks (one for digits and one for operators)
//if we encounter an operator then we pop two top digits and store their result in the top 
import java.util.*;
class Solution {
    public int evaluatePostfix(String[] arr) {
        Stack<Integer> dig=new Stack<>();
        Stack<Character> op=new Stack<>();
        for(String s:arr){
            char c=s.charAt(0); //to get "*" as '*' 
            //if its an operator
            if("+-*/^".indexOf(s)!=-1){ 
                int b=dig.pop();
                int a=dig.pop();
                int ans=calculate(a,b,c);
                dig.push(ans);
            }
            //if its a digit
            else{
                dig.push(Integer.parseInt(s)); //not (int)c
            }
        }
        return dig.peek();
    }
    //lets write a calculate function 
    public int calculate(int a,int b,char op){
        switch(op){
            case '*':
                return a*b;
            case '+':
                return a+b;
            case '-':
                return a-b;
            case '/':
                return (int)Math.floor((double)a/b); //black sheep 1
            case '^':
                return (int)Math.pow(a,b);  //black sheep 2
            default:
                System.out.println("Invalid input");
                return 0;
        }
    }
}