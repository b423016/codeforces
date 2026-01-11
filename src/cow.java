import java.io.*;
import java.util.*;

public class cow {
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
    }
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    private static void solve(FastReader sc) {
        int n = sc.nextInt();
        int k = sc.nextInt()-1;
        int[] a = new int[n];
        for(int i = 0; i< n; i++){
            a[i] = sc.nextInt();
        }
        int cow = a[k];
        swap(a,0,k);
        int ans = 0;
        ans = Math.max(ans, wins(a,0,cow));
        swap(a,0,k);
        int block = -1;
        for(int i = 0 ; i < k ; i++){
            if(a[i] > cow){
                block = i;
                break;
            }
        }
        if (block != -1) {
            swap(a, block, k);
            ans = Math.max(ans, wins(a, block, cow));
            swap(a, block, k);
        }
        System.out.println(ans);
    }
    private static int wins(int[] a , int i , int cow){
        int cnt = i>0 ? 1 : 0 ;
        for(int j = i+1 ; j < a.length ; j++){
            if(a[j] < cow){
                cnt++;
            }
            else
                break;
        }
        return cnt;
    }

    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        public FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }

        long nextLong() {
            return Long.parseLong(next());
        }

        double nextDouble() {
            return Double.parseDouble(next());
        }

        String nextLine() {
            String str = "";
            try {
                str = br.readLine();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return str;
        }
    }
}