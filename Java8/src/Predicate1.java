import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Predicate1 {
//    @Override
//    public boolean test(Integer t){
//        if(t%2==0) {
//            return true;
//        }else{
//        return false;
//        }
//    }

    public static void main(String[] args) {
//        Predicate<Integer> predicate =(t)->{
//            if(t%2==0) {
//                return true;
//            }else{
//                return false;
//            }
//
//        };
//        System.out.println(predicate.test(4));
//        Predicate<Integer> predicate =t-> t%2==0;
//        System.out.println(predicate.test(5));

        //Using Stream
        List<Integer> list= Arrays.asList(1,2,3,4,5,6,7,8);
       // list.stream().filter(predicate).forEach(t-> System.out.println("Print even "+t));
        list.stream().filter(t-> t%2==0).forEach(t-> System.out.println("Print even "+t));

    }
}
