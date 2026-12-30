//First non-repeating character from a given string

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class stream4 {
    public static void main(String[] args) {
        String input="ilovemyselfie";
        String result = Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x->x.getValue()==1)
                .findFirst().get().getKey();
        System.out.println(result);

    }
}
