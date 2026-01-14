import java.util.Scanner;

public class badge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] p = new int[n+1];
        for(int i = 1 ; i<= n; i++){
            p[i] = sc.nextInt();
        }
        StringBuilder res = new StringBuilder();
        for(int i = 1 ; i <= n; i++){
            res.append(cycle(i,p,n)).append(" ");
        }
        System.out.println(res.toString().trim());
    }
    private static int cycle(int str, int[] p, int n){
        boolean[] vis = new boolean[n+1];
        int curr = str;
        while(!vis[curr]){
            vis[curr] = true;
            curr = p[curr];
        }
        return curr;
    }
}
