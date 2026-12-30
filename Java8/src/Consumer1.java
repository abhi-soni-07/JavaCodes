import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Consumer1 {




    public static void main(String[] args) {
//        Consumer<Integer> consumer= t -> System.out.println("Print "+t);
//
//        consumer.accept(20);

        List<Integer> list= Arrays.asList(1,2,3,4,5);
        list.stream().forEach(t -> System.out.println("Print "+t));
    }
}
