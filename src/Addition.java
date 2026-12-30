//Addition of 2 numbers
import java.util.Scanner;

public class Addition {
    public static void main(String[] args)
    {
      int a=10,b=20;
      System.out.println("Addition of "+a+" and "+b+" = " +add(a,b));
    }
    static int add(int a, int b){
        int sum=a+b;
        return sum;
    }

}
