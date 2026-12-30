public class LL{
    public static void main(String[] args) {
        LLMain list=new LLMain();
        list.insertFirst(10);
        list.insertFirst(20);
        list.insertFirst(30);
        list.insertFirst(40);
        list.insertFirst(50);
        //list.display();
        list.insertFirst(1);
       // list.display();
        list.insertLast(99);
       // list.display();
        list.insert(5,3);
       // list.display();
        System.out.println(list.deleteFirst());
        list.display();
        System.out.println(list.deleteLast());
        list.display();
        System.out.println(list.delete(2));
        list.display();
        System.out.println(list.find(3));
        list.display();
    }
}