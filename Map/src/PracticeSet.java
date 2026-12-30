//Duplicates using sets

import java.util.HashSet;
import java.util.Set;

public class PracticeSet {
    public static void main(String[] args) {
        int arr[]={1,2,2,3};
        Set<Integer> seen = new HashSet<>();
        for(int x : arr){
            if(seen.contains(x)){
                System.out.println("Duplicate value is : "+x);
            }
            seen.add(x);
        }

    }
}
