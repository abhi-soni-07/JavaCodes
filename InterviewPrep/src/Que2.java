public class Que2 {
    public static void main(String[] args) {
//        int arr[]={1,2,3,4,5};
//        int target = 3;
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]==target){
//                System.out.println(i);
//            }
//        }
        int arr[][]={{1,2,3,4,5},{6,7,8,9,10}};
        int target = 3,rows=2,cols=5;
        for(int i=0;i<rows;i++){
           for(int j=0;j<cols;j++){
               if(arr[i][j]==target){
                   System.out.println(i+""+j);
               }
           }
        }
    }
}
