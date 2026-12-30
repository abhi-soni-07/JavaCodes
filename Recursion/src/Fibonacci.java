public class Fibonacci {
    public static void main(String[] args) {
        //int ans=fiboformula(50);
        int ans=fibo(4);
        System.out.println(ans);
    }
    static int fibo(int n){
        if(n<2){
            return n;
        }
        return fibo(n-1) + fibo(n-2);
    }

    static int fiboformula(int n){
        //This is the linear recurrence formula
        return (int)(Math.pow(((1+Math.sqrt(5))/2),n)/Math.sqrt(5));
    }
}
