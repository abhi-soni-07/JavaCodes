//Search in Range
public class LinearRange {
    public static void main(String[] args) {
        int[] nums={1,2,3,4,44,32,67,89};
        int target=44;
        System.out.println(search(nums,target,2,6));
    }
    static int search(int[] arr, int target,int start,int end){
        for (int i=start;i<=end;i++){
            //int element=arr[i];
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
}
