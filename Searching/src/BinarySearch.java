public class BinarySearch {
    public static void main(String[] args) {
        int arr[]={2,3,4,18,45,50,55,80};
        int target=32;
        System.out.println(search(arr,target));
    }
    static int search(int arr[],int target){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            //finding the middle element
            int mid=start+(end-start)/2;
            //searching left side
            if(target<arr[mid]){
                end=mid-1;
            }
            //searching right side
            else if(target>arr[mid]){
                start=mid+1;
            }
            //else, middle element would be the answer
            else {
                return mid;
            }
        }
        //if none of the condition satisfies
        return -1;
    }
}
