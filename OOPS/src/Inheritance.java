public class Inheritance {
    public static void main(String[] args) {
    dog d=new dog();
    d.animal();
    }
}
class Animal{
    String name;
    int age;
    public void animal(){
        System.out.println("Class animal is called");
    }
}
class dog extends Animal{

}
