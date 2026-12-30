public class LinearSearch {
    public static void main(String[] args) {
       int[] nums={23,45,1,2,8,9,-2,34,4};
       int target=-2;
       System.out.println(linearSearch(nums,target));
    }
    static int linearSearch(int[] arr,int target){
        if(arr.length==0){
            return -1;
        }
        for(int i=0;i<arr.length;i++){
//            int element=arr[i];
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
}
