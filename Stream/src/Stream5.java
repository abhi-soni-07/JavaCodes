//Second highest number

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Stream5 {
    public static void main(String[] args) {
        int []arr={1,23,4,55,6,78,9,44};
        Integer secondHighestNumber=Arrays.stream(arr)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();
        System.out.println(secondHighestNumber);
    }
}
