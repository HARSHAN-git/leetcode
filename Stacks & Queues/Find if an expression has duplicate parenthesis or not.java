//https://www.geeksforgeeks.org/dsa/find-expression-duplicate-parenthesis-not/
//simulate this expression ->(((a+(b)))+(c+d)) for the code to understand the logic
import java.util.*;
public class rough {
    public static int fun(String s){
        int dup=0;
        Stack<Character> stk=new Stack<>();
        Set<Character> set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c!=')'){
                stk.push(c);
            }
            else{ //if its ')'
                //pop until we get '('
                //and if there is no operator then its a waste of parentheses
                int counter=0; 
                while(stk.peek()!='('){
                    char curr=stk.pop();
                    if(curr == '+' || curr == '-' ||
                    curr == '*' || curr == '/'){ //if its an operator
                        counter++;
                    }
                }
                //remove the '('
                stk.pop();
                if(counter==0){
                    dup++;
                }
            }
        }
        return dup;
    }
    public static void main(String[] args) {
        // input balanced expression 
        String str = "((a+b)+(c+d)) ";
        System.out.print("No of duplicates:"+fun(str));
    }
}
