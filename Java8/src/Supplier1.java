import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class Supplier1 {
//    @Override
//    public String get(){
//        return "Hi Abhi";
//    }

    public static void main(String[] args) {
//        Supplier<String> supply=new Supplier1();
//        Supplier<String> supply=()-> "Hi Abhi";
//        System.out.println(supply.get());

        //Stream
        List<String> list= Arrays.asList("a","b","c");
        System.out.println(list.stream().findAny().orElseGet(()-> "Hi Abhi"));


    }
}
