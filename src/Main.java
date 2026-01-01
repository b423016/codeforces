import java.util.*;
import java.io.*;

public class Main {
//     int[] dx = {0,0,1,-1};
//     int[] dy = {1,-1,0,0};
//     int[] ddx = {0,0,1,-1,1,-1,1,-1};
//     int[] ddy = {1,-1,0,0,1,-1,-1,1};
//    final int inf = (int) 1e9 + 9;
//    final long biginf  = (long)1e18 + 7 ;
//    final long mod =  (long)1e9+7;
//long gcd(long equalize, long b) {
//    if (b == 0)
//        return equalize ;
//    return gcd(b, equalize % b);
//}
//public static void swap(int[] equalize, int i, int j) {
//    if (i >= 0 && i < equalize.length && j >= 0 && j < equalize.length) {
//        int temp = equalize[i];
//        equalize[i] = equalize[j];
//        equalize[j] = temp;
//    }
//}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0 )
        {
            solve(sc);
        }
        sc.close();
    }
    public static void solve(Scanner sc){

        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] arr1= new int[n];
        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
            arr1[i] = arr[i];
        }
        Arrays.sort(arr);
        int res=(1>>30) -1;
        for(int i = 0; i < n; i++)
        {
            if(arr[i] != arr1[i]){
                 res= res&(arr[i] & arr1[i]);
            }
        }
        System.out.println(res);
    }
}
