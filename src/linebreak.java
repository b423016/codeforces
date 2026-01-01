import java.util.Scanner;

public class linebreak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            sc.nextLine();

            String[] words = new String[n];
            for (int i = 0; i < n; i++) {
                words[i] = sc.nextLine();
            }

            int totalLength = 0;
            int maxWords = 0;

            for (String word : words) {
                if (totalLength + word.length() <= m) {
                    totalLength += word.length();
                    maxWords++;
                } else {
                    break;
                }
            }

            System.out.println(maxWords);
        }
        sc.close();
    }
}
