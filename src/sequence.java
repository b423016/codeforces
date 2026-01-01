import java.util.*;

public class sequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder res = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            Map<Integer, List<Integer>> bp = new HashMap<>();
            for (int i = 0; i < k; i++) {
                int b = sc.nextInt();
                int cost = sc.nextInt();
                bp.computeIfAbsent(b, x -> new ArrayList<>()).add(cost);
            }
            List<Integer> be = new ArrayList<>();
            for (List<Integer> prices : bp.values()) {

                prices.sort(Collections.reverseOrder());
                int sum = 0;
                for (int i = 0; i < prices.size(); i++) {
                    sum += prices.get(i);
                }
                be.add(sum);
            }
            be.sort(Collections.reverseOrder());
            int me = 0;
            for (int i = 0; i < Math.min(n, be.size()); i++) {
                me += be.get(i);
            }
            res.append(me).append("\n");
        }
        System.out.print(res);
        sc.close();
    }
}
