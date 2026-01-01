import java.util.*;

public class doremy {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int t= sc.nextInt();
        HashSet<Integer> setodd=new HashSet<>();
        HashSet<Integer> seteven=new HashSet<>();
        while(t-- > 0){
            int n= sc.nextInt();
            int[ ] a= new int[n];
            for(int i = 0 ; i < n ; i++)
            {
                a[i]=sc.nextInt();
                if(a[i]%2==0)
                    setodd.add(a[i]);
                else
                    seteven.add(a[i]);
            }
            if (setodd.size() == 1 && seteven.size() == 1) {
                System.out.println("yes");
            } else {
                System.out.println("no");
            }
        }
    }
}
