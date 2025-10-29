package h2;

public class H2_main {
    public static void main(String[] args) {
        int i = 1;
        int j = 31;
        int k = 21;
        int min = 0;
        int max = 0;
        if (i < k && i < j) {
            min = i;
        }
        if (k < j && k < i) {
            min = k;
        }
        if (j < i && j < k) {
            min = j;
        }
        if (i > k && i > j) {
            max = i;
        }
        if (k > j && k > i) {
            max = k;
        }
        if (j > i && j > k) {
            max = j;
        }
        System.out.println(min);
        System.out.println(max);
    }
}
