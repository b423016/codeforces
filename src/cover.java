import java.util.Scanner;

public class cover {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder result = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            if (s.contains("...")) {
                result.append(2).append("\n");
            } else {
                int emptyCount = 0;
                for (char c : s.toCharArray()) {
                    if (c == '.') {
                        emptyCount++;
                    }
                }
                result.append(emptyCount).append("\n");
            }
        }
        System.out.print(result);
        sc.close();
    }
}
