package arrayQues;
import java.util.*;
public class UnionArrays {
    public static List<Integer> findUnion(int[] a, int[] b) {
        Set<Integer> unionSet = new HashSet<>();//it's creating a new empty set designed to hold integers
        for (int num : a) {
            unionSet.add(num);
        }
        for (int num : b) {
            unionSet.add(num);
        }
        List<Integer> result = new ArrayList<>(unionSet);
        Collections.sort(result);//sorts the elements of the result list in ascending order by default.
        return result;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 2, 1};
        int[] b = {3, 2, 2, 3, 3, 2};
        System.out.println(findUnion(a, b)); 
    }
}

