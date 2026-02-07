import JAVA.Linked_List.Custom_LL;

void main(String[] args) {
    Custom_LL list = new Custom_LL();
    list.insertFirst(4);
    list.insertFirst(9);
    list.insertFirst(6);
    list.insertFirst(4);
    list.displayLL();
    list.insertLast(8);
    list.insertLast(2);
    list.insert(5,5);
    list.displayLL();
    list.deleteFirst();
    list.displayLL();
    System.out.println(list.deleteLast());

}