import java.util.*;
import java.io.*;

public class alicefirst {
    static class Point {
        int x, y, step;

        Point(int x, int y, int step) {
            this.x = x;
            this.y = y;
            this.step = step;
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Point)) return false;
            Point p = (Point) o;
            return x == p.x && y == p.y && step == p.step;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y, step);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();
            String s = sc.next();

            System.out.println(canReachTarget(s, a, b) ? "YES" : "NO");
        }
    }

    private static boolean canReachTarget(String pattern, int targetX, int targetY) {
        Set<Point> visited = new HashSet<>();
        int x = 0, y = 0;
        int len = pattern.length();
        int maxSteps = 1000;

        for (int step = 0; step < maxSteps; step++) {
            int patternPos = step % len;
            char move = pattern.charAt(patternPos);
            switch (move) {
                case 'N': y++; break;
                case 'S': y--; break;
                case 'E': x++; break;
                case 'W': x--; break;
            }
            if (x == targetX && y == targetY) {
                return true;
            }
            Point current = new Point(x, y, patternPos);
            if (!visited.add(current)) {
                return false;
            }
        }
        return false;
    }
}