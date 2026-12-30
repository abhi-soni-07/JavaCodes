//Shadowing

public class Prac6 {
    static int x=90;

    public static void main(String[] args) {
        System.out.println(x);
        int x=40;    //block scope
        System.out.println(x); //Shadowing or overlapping the same variable
        fun();
    }
    static void fun(){
        System.out.println(x);
    }
}
