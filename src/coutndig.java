public class coutndig {
    public int countDigitOne(int n) {
        int count=0;
        if(n <= 9) return 1;
        for(int i = 10 ; i<=n ; i++)
        {
            while (i > 0) {
                int dig = i%10;
                if(dig==1) count++;
                i /= 10;
            }
        }
        return count+1;

    }

    public static void main(String[] args) {
        coutndig obj = new coutndig();
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(obj.countDigitOne(n));
    }
}
