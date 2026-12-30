public class Recur2 {
    public static void main(String[] args) {
        print(1);
    }
    //Instead of calling function multiple time,
    // we can stick to one method with some logic which is called recursion
    static void print(int n){
        if(n==5){
            System.out.println(n);
            return;
        }
        System.out.println(n);
        print(n+1);
    }
//    static void print1(int n){
//        System.out.println(n);
//        print2(3);
//    }
//    static void print2(int n){
//        System.out.println(n);
//    }
}
