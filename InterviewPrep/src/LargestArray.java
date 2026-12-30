//to print secondhighest and secondlowest

public class LargestArray {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        System.out.println(secondHighest(arr));
        System.out.println(secondLowest(arr));
    }
    public static int secondHighest(int arr[]){
        int largest=arr[0];
        int secondLarge=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                secondLarge=largest;
                largest= arr[i];
            }
            else if(arr[i]<largest && arr[i]>secondLarge){
                secondLarge=arr[i];
            }
        }
        return secondLarge;
    }
    public static int secondLowest(int arr[]){
        int smallest=arr[0];
        int secondSmall= Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<smallest){
                secondSmall=smallest;
                smallest=arr[i];
            } else if (arr[i]!=smallest && arr[i]<secondSmall) {
                secondSmall=arr[i];
            }
        }
        return secondSmall;
    }
}
