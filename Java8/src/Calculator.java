interface Cal{
//    void switchOn();
//    void sum(int input);
      void subtract(int i1,int i2);
}

public class Calculator {
    public static void main(String[] args) {

        //Without Argument
//        Cal calculator=()-> System.out.println("Switch ON");
//        calculator.switchOn();

        //With Argument
//        Cal calcu=(input)-> System.out.println("Sum is "+input);
//        calcu.sum(233);

        //With 2 Arguments
        Cal call=(i1,i2)->{
            System.out.println(i2-i1);
        };
        call.subtract(20,10);
    }
}
