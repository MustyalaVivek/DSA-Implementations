class Node{
    int data;
    Node prev;
    Node next;
     Node(int data){
        this.data=data;
        this.next=null;
        this.prev=null;
    }
}

//insert At Beginning
public class DoublyLinkedList {
  private Node head;
  private Node tail;
  private int size=0;


  //insert At Beginning
  void insertAtBeginning(int data){
    Node newNode=new Node(data);
    if(head==null){
      head=tail=newNode;
    }
    else{
      newNode.next=head;
      head.prev=newNode;
      head=newNode;
    }
    size++;

  }

  //insert at end

  void insertAtEnd(int data){
    Node newNode=new Node(data);
    if(head==null){
      head=tail=newNode;
    }
    else{
      tail.next=newNode;
      newNode.prev=tail;
      tail=newNode;
    }
    size++;
  }

  //delete at first

  void deletefirst(){
    if(head==null){
        System.out.println("List is Empty");
    }
    if(head==tail){
      head=tail=null;
    }
    else{
      head=head.next;
      head.prev=null;
    }
    size--;
  }

  //delete at last

  void deletelast(){
    if(tail==null){
      System.out.println("List is empty");
    }

    if(head==tail){
      head=tail=null;
    }

    else{
      tail=tail.prev;
      tail.next=null;
    }
    size--;
  }

  //forward
  void forward(){
    System.out.println("Forward");
    Node temp=head;
    while (temp!=null) {
      System.out.print(temp.data+"->");
      
      temp=temp.next;
    }
    System.out.print("null");
    System.out.println();
  }

  //backward
  void backward(){
    System.out.println("Backward");
    Node temp=tail;
    while(temp!=null){
      System.out.print(temp.data+"->");
      temp=temp.prev;
    }
        System.out.print("null");
    System.out.println();
  }

  //size

  int size(){
    return size;
  }

  public static void main(String[] args) {
      DoublyLinkedList dl=new DoublyLinkedList();
      dl.insertAtBeginning(2);
      dl.insertAtBeginning(3);
      dl.insertAtBeginning(4);
      dl.insertAtBeginning(5);
      dl.insertAtEnd(6);
      dl.insertAtEnd(7);
      dl.forward();
      dl.backward();
      System.out.println("The size of the linked list is"+dl.size());
  }
}

