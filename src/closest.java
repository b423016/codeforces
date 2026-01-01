import java.util.Scanner;

public class closest {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int[] array = new int[n];

        for (int i =0 ; i< n;i++) {
            array[i]=sc.nextInt();
        }
        int closestIndex = findClosestToZero(array);
        int steps = Math.abs(array[closestIndex]);
        System.out.println( steps);

    }

    public static int findClosestToZero(int[] array) {
        int closestIndex = 0;
        int closestValue = Math.abs(array[0]);

        for (int i = 1; i < array.length; i++) {
            int absValue = Math.abs(array[i]);
            if (absValue < closestValue || (absValue == closestValue && array[i] > array[closestIndex])) {
                closestIndex = i;
                closestValue = absValue;
            }
        }

        return closestIndex;
    }
}
