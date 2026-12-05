//https://www.geeksforgeeks.org/problems/infix-to-postfix-1587115620/1
//i need to look out for two things here
//1.the high precedance opperator should be above the low precendance ones
//2.if a ')' comes pop the operators and add it to the expression until '('
//3.the equal precedence does not work for '^',so you gotta treat this differently
import java.util.*;
class Solution {
    public static String infixToPostfix(String s) {
        StringBuilder ans=new StringBuilder(); //our postfix expression
        //lets create a dict for precedance
        Map<Character,Integer> hm=new HashMap<>();
        hm.put('+',1);
        hm.put('-',1);
        hm.put('*',2);
        hm.put('/',2);
        hm.put('^',3);
        //lets create a stk to store the operators
        Stack<Character> stk=new Stack<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            //if its not an operator then add it to the answer
            if(!hm.containsKey(c) && c!='(' && c!=')'){ 
                ans.append(c);
            }
            else{ //now lets deal with the operators
                //lets handle the parentheses
                if(c=='('){
                    stk.push(c);
                }
                else if(c==')'){
                    while(stk.peek()!='('){
                        ans.append(stk.pop());
                    }
                    //let pop the '('
                    stk.pop();
                }
                //lets handle the operators with precedance
                else{
                    //execute the expressions if the curr opp(eg:'/') is greater than the below in the stack(eg:'+')
                    //execution means adding it to the postfix expression
                    //dont change when the top and curr are '^'
                    while(!stk.isEmpty() && stk.peek() != '(' &&
                          (hm.get(c) < hm.get(stk.peek()) ||
                          (hm.get(c).equals(hm.get(stk.peek())) && c != '^'))) {
                    
                        ans.append(stk.pop());
                    }
                    
                    stk.push(c);
                }
            }
        }
        while(!stk.isEmpty()){
            ans.append(stk.pop());
        }
        return ans.toString();
    }
}
//dont over complecate things 
/*
my code:

//if the stack is empty just add the operator
if(stk.isEmpty()){
    stk.push(c);
}
//if top is '/' and c='+' ,push it to the bottom
else if(
    stk.peek()!='(' && 
    (hm.get(c)<=hm.get(stk.peek()) || ((hm.get(c)==hm.get(stk.peek()) && c!='^')))
    ){
    //if equal means we want to execute the latest operator last 
    while(!stk.isEmpty() && stk.peek()!='(' && 
    (hm.get(c)<hm.get(stk.peek())|| (hm.get(c)==hm.get(stk.peek()) && c!='^'))
    ){
        ans.append(stk.pop());
    }
    //now add the low precedance operator
    stk.push(c);
}
else{ //the operator already has a higher or equal precedance to the top element 
    stk.push(c);
}

uncomplicated version:

while(!stk.isEmpty() && stk.peek() != '(' &&
      (hm.get(c) < hm.get(stk.peek()) ||
      (hm.get(c).equals(hm.get(stk.peek())) && c != '^'))) {

    ans.append(stk.pop());
}

stk.push(c);
*/