public class Stack {
    int top=-1;
    int size=5;
    int [] stack=new int[size];
    void push(int value){
        if(top==size-1){
            System.out.println("Stack Overflow");
            return;
        }
        else{
            stack[++top]=value;
            System.out.println(value+" inserted");
        }
    }
    void pop(){
        if(top==-1){
            System.out.println("Stack underflow");
        }
        else{
           System.out.println(stack[top--] +"   popped ");             
        }
    }

    void peek(){
        if(top==-1){
            System.out.println("Stack is empty");
        }
        else{
            System.out.println("Peek:"+stack[top]);
        }
    }

    void display() {
    if (top == -1) {
        System.out.println("Stack is empty");
    } else {
        System.out.println("Stack elements:");
        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
    }
}

    public static void main(String[] args) {
        Stack st=new Stack();
        System.out.println("Push Operations");
        System.out.println("****************");
        st.push(12);
        st.push(13);
        st.push(14);
        st.push(15);
        st.push(16);
        st.push(17);
        System.out.println("Pop Operations");
        System.out.println("****************");
        st.pop();
        System.out.println("Stack elements are:");
        System.out.println("*******************");
        st.display();
        System.out.println("The peek of the stack is:");
        System.out.println("***************************");
        st.peek();
    }
}
