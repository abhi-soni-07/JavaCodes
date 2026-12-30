//1295. Find Numbers with Even Number of Digits

public class Prob1295 {
    public static void main(String[] args) {
    int arr[]={12,345,2,6,7896};
        System.out.println(findNumbers(arr));
        //System.out.println(digit(7896));
        //System.out.println(even(1));
    }

    static int findNumbers(int[] nums){
        int count=0;
        for(int num : nums){
            if(even(num)){
                count++;
            }
        }
        return count;
    }
    static boolean even(int num){
        int number=digit(num);
        return number%2==0;
    }

    static int digit(int num){
        int count=0;
        while(num>0){
            count++;
            num=num/10;

        }
        return count;
    }
}
