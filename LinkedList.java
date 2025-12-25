class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class LinkedList{
    Node head;
    //insert at beginning   
    void insertAtBeginning(int data){
        Node newNode=new Node(data);
        newNode.next=head;
        head=newNode;
    }
    //insert at end
    void insertAtEnd(int data){
         Node newNode=new Node(data);
         Node temp=head;
         while(temp.next!=null){
            temp=temp.next;
         }
         temp.next=newNode;
    }
    
    //delete first

    void deletefirst(){
        if(head==null){
            System.out.println("Linked list is empty");
            return;
        }
        head=head.next; 
    }

    //delete last

    void deletelast(){
        if(head==null){
            System.out.println("Linked list is empty");
            return;
        }
        if (head.next==null){
            head=null;  
        }

    }

    public static void main(String[] args) {
        Node n=new Node(2);
        Node n1=new Node(6);
    }
}