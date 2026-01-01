import java .util.*;
public class major_oak{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int t= sc.nextInt();

        while(t-- > 0)
        {
            int n=sc.nextInt();
            int k=sc.nextInt();
            int i = ((n + 1) * n / 2 - (n - k) * (n - k + 1) / 2) % 2;
            if(i ==0)
            {
                System.out.println("yes");
            }
            else{
                System.out.println("no");
            }
        }
    }
}