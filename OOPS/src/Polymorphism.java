public class Polymorphism {
    public void printInfo(String name, int age){
        System.out.println(name + " is Abhi and " + age + " is age" );
    }
    public void printInfo(int age){
        System.out.println("age is : "+age);
    }
    public void printInfo(String name){
        System.out.println("Name is " +name);
    }
}
class OOPS{
    public static void main(String[] args) {
        Polymorphism p =new Polymorphism();
        p.printInfo(25);
        p.printInfo("Abhi",26);
        p.printInfo("lalllaaooo");
    }
}
