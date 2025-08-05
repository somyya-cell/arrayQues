package arrayQues;
import java.util.*;
public class merge {
	public static void merge(int[] a, int[] b, int n, int m) {
        int gap = (int) Math.ceil((n + m) / 2.0);
        while (gap > 0) {
            int i = 0;
            int j = gap;
            while (j < n + m) {
                if (j < n && a[i] > a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                } else if (j >= n && i < n && a[i] > b[j - n]) {
                    int temp = a[i];
                    a[i] = b[j - n];
                    b[j - n] = temp;
                } else if (i >= n && j >= n && b[i - n] > b[j - n]) {
                    int temp = b[i - n];
                    b[i - n] = b[j - n];
                    b[j - n] = temp;
                }
                i++;
                j++;
            }
            if (gap == 1) break;
            gap = (int) Math.ceil(gap / 2.0);
        }
    }
    public static void main(String[] args) {
        int[] a = {2, 4, 7, 10};
        int[] b = {2, 3};
        merge(a, b, a.length, b.length);
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));
    }
}



