public class OrderAgnosticBinary {
    public static void main(String[] args) {
        //for Ascending
        int arr[]={1,2,3,4,5,6,7,8,9};
        //for Descending
        //int arr[]={9,8,7,6,5,4,3,2,1};
        int target=7;
        System.out.println(orderAgnostic(arr,target));
    }
    static int orderAgnostic(int arr[],int target){
        int start=0;
        int end=arr.length-1;
        //checking if the array element is in Asc or Desc order
        boolean isAsc=arr[start]<arr[end];

        while (start<=end){
            int mid=start+(end-start)/2;

            if(target==arr[mid]){
                return mid;
            }

            if(isAsc){
                if(target<arr[mid]){
                    end=mid-1;
                }else {
                    start=mid+1;
                }
            }else {
                if(target>arr[mid]){
                    end=mid-1;
                }else {
                    start=mid+1;
                }
            }
        }
        return -1;
    }
}
