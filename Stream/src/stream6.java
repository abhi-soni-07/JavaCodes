//Longest String in given array

import java.util.Arrays;

public class stream6 {
    public static void main(String[] args) {
        String []input = {"Java","Spring","Microservices"};
        String longestString = Arrays.stream(input)
                .reduce((word1,word2)->word1.length()>word2.length()?word1:word2)
                        .get();
        System.out.println(longestString);
    }
}
