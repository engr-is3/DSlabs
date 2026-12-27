package CircularLinkedList;

public class Main {
    public static  void main(String[] args){
      CircularLinkedList<Integer> clist=new CircularLinkedList<Integer>();
      clist.addFirst(1);
      clist.addFirst(2);
      clist.addFirst(8);
      clist.addLast(7);
      clist.addLast(6);
      clist.addLast(3);
      clist.addLast(5); // 2 1 6 7 3
      clist.removeFirst();
      clist.removelast();
      System.out.println(clist.getFirst());
      System.out.println(clist.getLast());
      clist.display(); // 2 -->1-->6-->7-->3-->go First2
         clist.rotate();
         clist.display();



    }

}
