package JAVA.Linked_List;

public class Custom_LL {

    private Node head;
    private Node tail;
    private int size;
    public Custom_LL() {
        this.size = 0;
    }

    public void insertFirst(int val){
        Node node=new Node(val);
        node.next=head;
        head=node;

        if(tail==null){
            tail=head;
        }
        size+=1;
    }
    public void insertLast(int val){
        if(head==tail){
            insertFirst(val);
            return;
        }

        Node node=new Node(val);
        tail.next=node;
        tail=node;
        size+=1;
    }
    public void insert(int val,int index){
        if(index > size){
            throw new RuntimeException("Index Not Exist");
        }
        if(index==0){insertFirst(val);}
        if(index==size){insertLast(val);}

        Node temp=head;
        for (int i = 1; i <index ; i++) {
            temp=temp.next;
        }
        Node node=new Node(val,temp.next);
        temp.next=node;

        size++;
    }


    public void displayLL(){
        Node temp=head;

        while (temp!=null){
            System.out.print(temp.value + "->");
            temp=temp.next;

        }
        System.out.println("End");
    }

    public void deleteFirst(){
     // int val= head.value;
        head=head.next;

        if(head==null){
            tail=null;
        }
        size--;
    }

    public int deleteLast(){
    if(size<=1){
        deleteFirst();
        return head.value;

    }
    Node node=get(size-2);
    tail=node;
    tail.next=null;
    return tail.value;
    }

    public Node get(int index){
        Node node=head;
        for (int i = 1; i < index; i++) {
            node=node.next;

        }
    return node;
    }


    private class Node{
        private int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
        public Node(){};

    }
}
