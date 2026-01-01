import java.util.*;
import java.io.*;

public class sages
{
    static class Requirement {
        int region;
        char operation;
        long value;

        Requirement(int region, char operation, long value) {
            this.region = region;
            this.operation = operation;
            this.value = value;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // countries
        int k = sc.nextInt(); // regions
        int q = sc.nextInt(); // queries

        // Read initial values
        long[][] initial = new long[n][k];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < k; j++) {
                initial[i][j] = sc.nextLong();
            }
        }

        long[][] dp = new long[n][k];
        for(int j = 0; j < k; j++) {
            dp[0][j] = initial[0][j];
        }

        for(int i = 1; i < n; i++) {

            for(int j = 0; j < k; j++) {
                dp[i][j] = dp[i-1][j] | initial[i][j];
            }
        }
        while(q-- > 0) {
            int m = sc.nextInt();
            boolean found = false;

            ArrayList<Requirement> reqs = new ArrayList<>();
            for(int i = 0; i < m; i++) {
                int r = sc.nextInt() - 1;
                char op = sc.next().charAt(0);
                long val = sc.nextLong();
                reqs.add(new Requirement(r, op, val));
            }
            for(int country = 0; country < n; country++) {
                boolean validCountry = true;

                for(Requirement req : reqs) {
                    long value = dp[country][req.region];

                    if(req.operation == '<') {
                        if(value >= req.value) {
                            validCountry = false;
                            break;
                        }
                    } else {
                        if(value <= req.value) {
                            validCountry = false;
                            break;
                        }
                    }
                }

                if(validCountry) {
                    System.out.println(country + 1);
                    found = true;
                    break;
                }
            }

            if(!found) {
                System.out.println(-1);
            }
        }

        sc.close();
    }
}