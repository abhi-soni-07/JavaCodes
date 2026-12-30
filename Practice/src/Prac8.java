 //MAximum value in an array
//Maximum vlaue in range

public class Prac8 {
    public static void main(String[] args) {
        int[] arr={1,90,24,2,99,38};
        int ans= maxItem(arr,1,4);
        System.out.println(ans);
    }
    static int maxItem(int[] arr,int start, int end){
        int max=start;
        for(int i=start;i<=end;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }


//    static int maxItem(int[] arr){
//        int max=arr[0];
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]>max){
//                max=arr[i];
//            }
//        }
//        return max;
//    }
}
