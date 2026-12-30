import java.util.Arrays;

public class Linear2D {
    public static void main(String[] args) {
        int [][] arr={{32,54,12,3},{86,9,45,22},{1,5,13}};
        int target=45;
        int ans[]=search(arr,target);
        System.out.println(Arrays.toString(ans));
    }
    static int[] search(int arr[][],int target){
        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr[row].length;col++){
                if(arr[row][col]==target){
                    return new int[]{row,col};
                }
            }
        }
        return new int[]{-1,-1};
    }
}
