import java.lang.reflect.Array;
import java.util.Arrays;

public class LinearString {
    public static void main(String[] args) {
        String name="Abhishek";
        char target='i';
        System.out.println(search(name,target));
        //System.out.println(Arrays.toString(name.toCharArray()));
    }
    static boolean search(String str,char target){

        for(char ch: str.toCharArray()){
            if(ch==target){
                return true;
            }
        }

//        for(int i=0;i<str.length();i++){
//            char ch = str.charAt(i);
//            if(ch==target){
//                return true;
//            }
//        }
        return false;
    }
}
