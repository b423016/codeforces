import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class product {

    private static final int MOD = 1_000_000_007;
    private static final int MAX_EXPONENT = 60; 
    private static long[] fact;
    private static long[] invFact;
    private static long N, A;
    private static List<Map.Entry<Long, Integer>> bFactors;
    private static long totalWaysCount;

    public static void main(String[] args) {
        precomputeFactorials();
        try (Scanner scanner = new Scanner(System.in)) {
            int T = scanner.nextInt();
            for (int t = 1; t <= T; t++) {
                N = scanner.nextLong();
                A = scanner.nextLong();
                long B = scanner.nextLong();
                solve(t, B);
            }
        }
    }

    private static void solve(int caseNum, long B) {
        Map<Long, Integer> bFactorMap = getPrimeFactorization(B);
        bFactors = new ArrayList<>(bFactorMap.entrySet());
        totalWaysCount = 0;
        generateDivisorsAndCount(0, 1, new ArrayList<>());

        System.out.println("Case #" + caseNum + ": " + totalWaysCount);
    }
    private static void generateDivisorsAndCount(int factorIndex, long currentK, List<Integer> kExponents) {
        if (factorIndex == bFactors.size()) {
            long ways1 = 1;
            for (int exponent : kExponents) {
                ways1 = (ways1 * combinations(N, exponent)) % MOD;
            }
            long ways2 = 1;
            for (int i = 0; i < bFactors.size(); i++) {
                int b_exponent = bFactors.get(i).getValue();
                int k_exponent = kExponents.get(i);
                ways2 = (ways2 * combinations(N, b_exponent - k_exponent)) % MOD;
            }

            long term = (ways1 * ways2) % MOD;
            totalWaysCount = (totalWaysCount + term) % MOD;
            return;
        }

        Map.Entry<Long, Integer> currentFactor = bFactors.get(factorIndex);
        long prime = currentFactor.getKey();
        int maxExponent = currentFactor.getValue();
        long tempK = currentK;

        for (int exp = 0; exp <= maxExponent; exp++) {
            if (tempK > A) {
                break;
            }

            kExponents.add(exp);
            generateDivisorsAndCount(factorIndex + 1, tempK, kExponents);
            kExponents.remove(kExponents.size() - 1); 
            if (prime > A / tempK) { 
                tempK = A + 1; 
            } else {
                tempK *= prime;
            }
        }
    }

    private static void precomputeFactorials() {
        fact = new long[MAX_EXPONENT + 1];
        invFact = new long[MAX_EXPONENT + 1];
        fact[0] = 1;
        invFact[0] = 1;
        for (int i = 1; i <= MAX_EXPONENT; i++) {
            fact[i] = (fact[i - 1] * i) % MOD;
            invFact[i] = power(fact[i], MOD - 2);
        }
    }

    private static long power(long base, long exp) {
        long res = 1;
        base %= MOD;
        while (exp > 0) {
            if (exp % 2 == 1) res = (res * base) % MOD;
            base = (base * base) % MOD;
            exp /= 2;
        }
        return res;
    }

    private static long combinations(long n, int k) {
        if (k < 0) return 0;
        if (k == 0) return 1;
        if (k > MAX_EXPONENT) return 0; 

        long numerator = 1;
        long nMod = n % MOD;
        for (int i = 0; i < k; i++) {
            numerator = (numerator * (nMod + i)) % MOD;
        }
        return (numerator * invFact[k]) % MOD;
    }

    private static Map<Long, Integer> getPrimeFactorization(long num) {
        Map<Long, Integer> factors = new HashMap<>();
        for (long i = 2; i * i <= num; i++) {
            while (num % i == 0) {
                factors.put(i, factors.getOrDefault(i, 0) + 1);
                num /= i;
            }
        }
        if (num > 1) {
            factors.put(num, 1);
        }
        return factors;
    }
}