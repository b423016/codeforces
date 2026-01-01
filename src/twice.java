import java.util.HashMap;
import java.util.Scanner;

public class twice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            HashMap<Integer, Integer> frequencyMap = new HashMap<>();
            for (int num : a) {
                frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
            }
            int maxScore = 0;
            for (int freq : frequencyMap.values()) {
                maxScore += freq / 2;
            }
            System.out.println(maxScore);
        }
        sc.close();
    }
}
