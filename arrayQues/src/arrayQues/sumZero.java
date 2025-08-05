package arrayQues;
import java.util.*;
public class sumZero {
    public static List<List<Integer>> getPairs(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        Set<List<Integer>> pairs = new HashSet<>();
        for (int num : arr) {
            int complement = -num;
            if (seen.contains(complement)) {
                List<Integer> pair = Arrays.asList(Math.min(num, complement), Math.max(num, complement));
                pairs.add(pair);
            }
            seen.add(num);
        }
        List< List<Integer>> result = new ArrayList<>(pairs);
        result.sort((a, b) -> {
            if (!a.get(0).equals(b.get(0))) {
                return a.get(0) - b.get(0);
            } else {
                return a.get(1) - b.get(1);
            }
        });
        return result;
    }
    public static void main(String[] args) {
        int[] arr = {-1, 0, 1, 2, -1, -4};
        System.out.println(getPairs(arr));
    }
}

