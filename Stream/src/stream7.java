//printing the number starting from 1

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class stream7 {
    public static void main(String[] args) {
        int []arr={1,22,33,12,21,11};
        List<String> list = Arrays.stream(arr)
                .boxed()
                .map(s->s+"")
                .filter(s->s.startsWith("2"))
                .collect(Collectors.toList());
        System.out.println(list);
    }
}
