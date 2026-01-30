import java.util.Scanner;

public class transportation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int t = sc.nextInt();
        int[] a = new int[n];
        for(int i = 1 ; i< n ; i++){
            a[i] = sc.nextInt();
        }
        int i = 1;
        while(i < t)
            i += a[i];
        if(i == t)
            System.out.println("Yes");
        else
            System.out.println("No");
        sc.close();
    }
}
