//https://www.geeksforgeeks.org/problems/implement-two-stacks-in-an-array/1
//it was way too easy 
//we just gotta implement basic stack operations using an array
//just divide the arr into two and make the pointers grow towards each other
class twoStacks {
    int[] arr = new int[100];
    int size = 100;
    int top1, top2;

    twoStacks() {
        // Initialize the top pointers of both stacks
        top1=-1;
        top2=arr.length;
    }

    void push1(int x) {
        // Insert the given element at the top of the first stack
        arr[++top1]=x;
    }

    void push2(int x) {
        // Insert the given element at the top of the second stack
        arr[--top2]=x;
    }

    int pop1() {
        // Remove and return the top element of the first stack
        // Return -1 if the stack is empty
        if(top1==-1){
            return -1;
        }
        int num=arr[top1];
        arr[top1--]=0;
        return num;
    }

    int pop2() {
        // Remove and return the top element of the second stack
        // Return -1 if the stack is empty
        if(top2==arr.length){
            return -1;
        }
        int num=arr[top2];
        arr[top2++]=0;
        return num;
    }
}