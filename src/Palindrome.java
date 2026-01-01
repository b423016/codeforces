import java.util.Scanner;
public class Palindrome
{   public static boolean isPalindrome(String x)
        {
           int l=0;
           int r=x.length()-1;
           while(l<r)
           {
               if(x.charAt(l)!=x.charAt(r))
               {
                   return false;
               }
               l++;
               r--;
           }
           return true;
        }
    public static String result(String s, int moves , boolean aliceTurn)
    {
        if(isPalindrome(s))
        {
            return aliceTurn ? "ALICE" : "BOB";
        }
        if(moves==0)
        {  return "BOB" ;}
        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - i - 1)) {
                String newStr = s.substring(0, i) + s.charAt(s.length() - i - 1) + s.substring(i + 1, s.length() - i - 1) + s.charAt(i) + s.substring(s.length() - i);
                return result(newStr, moves - 1, !aliceTurn);
            }
        }
    return "BOB";
    }
    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            int t = sc.nextInt();

            while (t-- > 0) {
                String s = sc.next();
                int moves = sc.nextInt();
                System.out.println(result(s, moves, true));
            }
        }
    }

