package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<Integer>sList=new  SinglyLinkedList <Integer>();
        sList.addLast(12);
        sList.addFirst(1);
        sList.addFirst(2);
        sList.addLast(6);
        sList.removeFirst();
        sList.removeLast();
        System.out.println(sList.getLast());
        sList.display();

    }
}
