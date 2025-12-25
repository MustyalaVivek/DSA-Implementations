public class Queue {
    int size=5; 
    int queue[]=new int[size];
    int front=0;
    int rear=-1;
    public void enqueue(int value){
        if(rear==size-1){
            System.out.println("Queue Overflow");
        }
        
        else{
            queue[++rear]=value;
            System.out.println(value+" inserted");
        }
    }

    void dequeue(){
        if(rear==-1){
            System.out.println("Queue Underflow");
        }
        else{
            System.out.println(queue[front++] +" Removed");
        }

    }

    void display(){
        for(int i=front;i<queue.length;i++){
            System.out.print(queue[i]+" ");
        }
    }

    void isFull(){
        if(rear==size-1){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
        
    }
    public static void main(String[] args) {
        Queue queue=new Queue();
        queue.enqueue(2);
        queue.enqueue(3);
        queue.enqueue(4);
        queue.enqueue(5);
        queue.enqueue(6);
        queue.dequeue();
        System.out.println("Queue Elements are:");
        queue.display();
        System.out.println();
        queue.isFull();
    }

}
