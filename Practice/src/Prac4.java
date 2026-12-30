public class Prac4 {
    public static void main(String[] args) {
        String name="Abhishek";
        changeName(name);
        System.out.println(name);
    }
    static String changeName(String naam){
        naam="Ankit";
        return naam;
    }
}//output will be Abhishek as String can't be modify as they are immutable.
