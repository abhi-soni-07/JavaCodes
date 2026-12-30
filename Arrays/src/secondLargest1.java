public class secondLargest1 {
    public static void main(String[] args) {
       int arr[]={43,62,12,44,23,50,65};
       int largest=arr[0];
       int secondLargest=-1;
       for(int i=1;i<arr.length;i++){
           if(arr[i]>largest){
               secondLargest=largest;
               largest=arr[i];
           }
           else if (arr[i]>secondLargest){
               secondLargest=arr[i];
           }
       }
        System.out.println(secondLargest);
    }
}
