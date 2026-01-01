import java.util.*;

public class pspsps {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int testCases = scanner.nextInt();

        while (testCases-- > 0) {
            int length = scanner.nextInt();
            String sequence = scanner.next();
            int[] minValues = new int[length];
            Arrays.fill(minValues, length);

            for (int i = 0; i < length; i++) {
                if (sequence.charAt(i) == 'p') {
                    for (int j = 0; j <= i; j++) {
                        minValues[j] = Math.min(minValues[j], i + 1);
                    }
                }
                if (sequence.charAt(i) == 's') {
                    for (int j = i; j < length; j++) {
                        minValues[j] = Math.min(minValues[j], length - i);
                    }
                }
            }

            List<List<Integer>> possibleValues = new ArrayList<>(length);
            for (int i = 0; i < length; i++) {
                possibleValues.add(new ArrayList<>());
                for (int j = 1; j <= minValues[i]; j++) {
                    possibleValues.get(i).add(j);
                }
            }

            int[] match = new int[length + 1];
            Arrays.fill(match, -1);

            int matches = 0;
            for (int i = 0; i < length; i++) {
                boolean[] visited = new boolean[length + 1];
                if (findMatch(i, visited, possibleValues, match)) {
                    matches++;
                }
            }

            boolean isValid = (matches == length);
            System.out.println(isValid ? "YES" : "NO");
        }

        scanner.close();
    }

    private static boolean findMatch(int index, boolean[] visited, List<List<Integer>> possibleValues, int[] match) {
        for (int value : possibleValues.get(index)) {
            if (!visited[value]) {
                visited[value] = true;
                if (match[value] < 0 || findMatch(match[value], visited, possibleValues, match)) {
                    match[value] = index;
                    return true;
                }
            }
        }
        return false;
    }
}
