import java.util.*;
public class linear_keyboard
{
    public static int key(String keyboard, String s, int i , int total)
    {
        int td=0;
        if(i==s.length()-1) {
            return td;
        }
            int curr = keyboard.indexOf(s.charAt(i));
            int next = keyboard.indexOf(s.charAt(i+1));
            td += Math.abs(curr-next);
            return key(keyboard, s, i+1, td);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        String keyboard="";
        String s="";
        while(t>0) {
            keyboard = sc.nextLine();
            s= sc.next();
        }
        System.out.println(key(keyboard,s,0,0));
    }
}
