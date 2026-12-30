import java.util.Scanner;

//Trailing zero of factorial
public class TrailingZero {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int result = countZero(200);
        System.out.println(result);
    }
    static int countZero(int n) {
        int count = 0;
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
       return fact = n / 5 + n/25;
    }
}
