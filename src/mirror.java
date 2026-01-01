import java.util.Scanner;

public class mirror {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        scanner.nextLine();

        while (t-- > 0) {
            String a = scanner.nextLine();
            System.out.println(getMirroredString(a));
        }
    }

    public static String getMirroredString(String a) {
        StringBuilder result = new StringBuilder();
        for (int i = a.length() - 1; i >= 0; i--) {
            char c = a.charAt(i);
            switch (c) {
                case 'p':
                    result.append('q');
                    break;
                case 'q':
                    result.append('p');
                    break;
                case 'w':
                    result.append('w');
                    break;
            }
        }
        return result.toString();
    }
}