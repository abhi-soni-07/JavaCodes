//trailing zeros - ex: 5! = 120, so trailing zero is 1(zero's at the end)

public class TrailingZero {
    public static void main(String[] args) {
        int n=5;
        System.out.println(trailingZero(n));
    }
    public static int trailingZero(int n){
        int powOf5=5;
        int result=0;
        while(n>=powOf5){
            result += (n/powOf5);
            powOf5 *= 5;
        }
        return result;
    }
}
