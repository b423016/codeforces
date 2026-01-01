class good_no {
    public static int countGoodNumbers(long n) {
        double max=Math.pow(10,n);
        int count=0;
        for(int j=1;j<max;j++)
        {
            int a=j%10;
            if(a%2==0 && j%2 ==0)
            {
                count++;
            }
            else if(isPrime(j))
            {
                count++;
            }
        }
        return count;
    }
    public static boolean isPrime(int x)
    {
        if(x==2)
        {
            return true;
        }
        for(int i=2;i<Math.sqrt(x);i++)
        {
            if(x%i==0)
            {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        long n=2;
        int b=countGoodNumbers(n);
        System.out.println(countGoodNumbers(n));
    }
}
