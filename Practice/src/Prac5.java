import java.util.Arrays;

public class Prac5 {
    public static void main(String[] args) {
        int a []={10,20,30,40};
        change(a);
        System.out.println(Arrays.toString(a));

    }
    static void change(int []nums){
        nums[0]=99;

    }
}//here 10 will be replaced by 99 as we are modifying the array
