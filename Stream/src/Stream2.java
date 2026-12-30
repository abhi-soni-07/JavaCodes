//duplicate elements in a given String

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import static java.util.Arrays.stream;

public class Stream2 {
    public static void main(String[] args) {
        String input="ilovemyselfie";
       List<String> map=Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
               .entrySet()
               .stream()
               .filter(x->x.getValue()>1)
               .map(Map.Entry::getKey)
               .collect(Collectors.toList());

        System.out.println(map);

    }
}
