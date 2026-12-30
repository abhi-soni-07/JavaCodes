public class oopsImp {
    String name;
    int age;

    public void printinfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
    oopsImp(String name, int age){
        this.name=name;
        this.age=age;
    }
}
class Student{
    public static void main(String[] args) {
        oopsImp op=new oopsImp("Ankit",26);
        op.printinfo();
    }
}
