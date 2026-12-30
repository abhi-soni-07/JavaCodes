import java.util.*;
import java.util.HashMap;

public class PracticeAnagram {
    public static void main(String[] args) {
        String[] input = {"eat","tea","tan","ate","nat","bat"};
        List<List<String>> output = isAnagram(input);
        System.out.println(output);
    }
    public static List<List<String>> isAnagram(String[] str){
        Map<String, List<String>> map = new HashMap<>();
        for(String input : str){
            char[] ch = input.toCharArray();
            Arrays.sort(ch);
            String val=new String(ch);
            map.putIfAbsent(val,new ArrayList<>());
            map.get(val).add(input);
        }
        return new ArrayList<>(map.values());
    }
}
