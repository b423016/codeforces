import java.util.*;

import static java.util.Collections.swap;

public class jagged {
    public static void swap(int[] a, int i, int j) {
        if (i >= 0 && i < a.length && j >= 0 && j < a.length) {
            int temp = a[i];
            a[i] = a[j];
            a[j] = temp;
        }
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            if(a[0]==1)
            {
                System.out.println("yes");
            }
            else
            {
                System.out.println("no");
            }
//            for (int i = 1; i < n-1; i++) {
//                if(equalize[i] > equalize[i+1] && equalize[i] > equalize[i-1])
//                {
//                    swap(equalize,i,i+1);
//                }
//
//            }
//            int count=0;
//            for (int i = 0; i < n; i++) {
//                if (equalize[i] == b[i]) {
//                    count++;
//                }
//            }
//                if(count==n)
//                {
//                    System.out.println("yes");
//                }
//                else{
//                    System.out.println("no");
//                }

        }
    }
}
