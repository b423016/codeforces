import java.util.*;

public class layer {
    static List<Integer> getLayer(List<List<Integer>> grid, int layerNum) {
        int n = grid.size();
        int m = grid.get(0).size();
        List<Integer> result = new ArrayList<>();
        if (layerNum >= Math.min(n/2, m/2)) {
            return result;
        }
        for (int j = layerNum; j < m - layerNum; j++) {
            result.add(grid.get(layerNum).get(j));
        }
        for (int i = layerNum + 1; i < n - layerNum; i++) {
            result.add(grid.get(i).get(m - 1 - layerNum));
        }
        for (int j = m - 2 - layerNum; j >= layerNum; j--) {
            result.add(grid.get(n - 1 - layerNum).get(j));
        }
        for (int i = n - 2 - layerNum; i > layerNum; i--) {
            result.add(grid.get(i).get(layerNum));
        }

        return result;
    }
    static int findPatternInCircular(List<Integer> arr, String pattern) {
        StringBuilder sb = new StringBuilder();
        for (int num : arr) {
            sb.append(num);
        }
        String str = sb.toString();
        str = str + str;

        int count = 0;
        int index = str.indexOf(pattern);
        while (index != -1 && index < arr.size()) {
            count++;
            index = str.indexOf(pattern, index + 1);
        }

        return count;
    }

    static int solveTestCase(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();

        List<List<Integer>> grid = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String line = sc.next();
            List<Integer> row = new ArrayList<>();
            for (char c : line.toCharArray()) {
                row.add(c - '0');
            }
            grid.add(row);
        }

        int totalCount = 0;
        int numLayers = Math.min(n/2, m/2);
        String pattern = "1543";

        for (int layer = 0; layer < numLayers; layer++) {
            List<Integer> layerDigits = getLayer(grid, layer);
            if (!layerDigits.isEmpty()) {
                totalCount += findPatternInCircular(layerDigits, pattern);
            }
        }

        return totalCount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            System.out.println(solveTestCase(sc));
        }

        sc.close();
    }
}