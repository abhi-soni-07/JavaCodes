//number of occurance of a particular number

public class Prac3 {
    public static void main(String[] args) {
        int ans=Occurance(1223344445);
        System.out.println(ans);
    }
    static int Occurance(int n){
        int count=0;
        while (n>0){
            int rem=n%10;

            if(rem==3){
                count++;
            }
            n=n/10;
        }
        return count;
    }
}
